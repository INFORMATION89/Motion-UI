# Motion Runtime Design Notes

**Updated:** 2026-11-28  
**Current baseline:** `main` at `667fd705ff4dab4124579c2828d1cc1e3cfc18ad`.  
**Status:** the AmbientClock implementation and eight deterministic JVM ticker tests were merged in PR #29. The implementation batch's CI run #226 passed on `370081c`; the later code-bearing main push after PR #26 passed Build run [#46157174787](https://github.com/INFORMATION89/Motion-UI/actions/runs/46157174787) on `109b4e3`. The latest main run [#46158617816](https://github.com/INFORMATION89/Motion-UI/actions/runs/46158617816) was documentation-only and skipped Gradle steps. No emulator, physical-device, TalkBack, or haptics result is claimed. Sections §2–§4 remain design only, with no implementation.

## 1. Ambient clock: inactive state suspends frame requests

Source: `motion/src/main/kotlin/io/github/information89/motion/AmbientClock.kt`.

The original implementation requested a frame callback on every display frame while the lifecycle was RESUMED, even when `running` was false. PR #29 corrected this: the ticker now observes the active predicate and cancels its frame loop while inactive.

### Delivered behavior

- `snapshotFlow { running() }` observes the predicate and `collectLatest` cancels the active ticker immediately when it becomes false.
- `running` must read Compose snapshot state. A plain mutable variable or other non-snapshot source will not notify the ticker when it changes. The lambda itself may be replaced on recomposition; `rememberUpdatedState` keeps the latest lambda.
- Active ticks run in `withFrameNanos` and are gated by frame timestamps, within a 1 ms tolerance of the requested interval.
- A cancellable timer wakes shortly before the next eligible frame and only avoids requesting frames that would be skipped; it never lengthens the period.
- The previous tick timestamp is retained across inactive/active transitions so rapid toggling cannot exceed the configured cap.
- The public `rememberAmbientClock(fps, running)` signature, 1–120 FPS clamp, wall-clock time source, and `RESUMED` lifecycle boundary are preserved.

The earlier delay-per-frame implementation stacked its delay on top of the next vsync wait and delivered about 20 fps for a 30 fps request at 60 Hz, 24 fps at 120 Hz, and 30 fps for a 60 fps request at 60 Hz. The timestamp-gated implementation restores the requested cadence to within one display frame.

### Regression coverage

Eight deterministic JVM tests in `motion/src/test/kotlin/io/github/information89/motion/AmbientClockTickerTest.kt` cover:

- Inactive state requests no frames.
- Snapshot-state activation starts the ticker; deactivation cancels a pending frame.
- 30 fps produces 30 ± 1 ticks per virtual second at 60 Hz and 120 Hz.
- 60 fps produces 60 ± 1 ticks per virtual second at 60 Hz.
- Rapid true/false/true toggling does not exceed the configured cap.
- A replaced `running` lambda is honored.

The tests use a manual `MonotonicFrameClock` and coroutine virtual time; they do not use wall-clock sleeps.

Still not covered: lifecycle STOP/RESUME integration and wall-clock phase after resume, which require a Compose host. Instrumentation, emulator, device, TalkBack, and physical haptics are not claimed by these JVM tests.

## 2. System motion preferences: keep Android observation internal

Current `rememberReducedMotion()` and `rememberAmbientMotionAllowed()` are remembered snapshots. They do not observe later changes to animator duration scale or battery saver.

Recommended design boundary:

- One internal Android-specific source of system-motion state, scoped to the current composition/context and disposed with it.
- Observe animator-duration-scale changes through a `ContentObserver`.
- Observe battery-saver transitions through the documented power-save-mode broadcast.
- Publish the combined values as Compose state; avoid a process-global mutable preference cache.
- Handle registration/unregistration, context changes, lifecycle, and API-level receiver requirements explicitly.
- Keep the existing public composable names and Boolean return types initially. Do not add a new public settings API or multiplatform abstraction.

The implementation must decide whether the two existing helpers share one observer owner or use one narrowly scoped observer each. Prefer one shared internal owner only if it avoids duplicate registrations without coupling unrelated compositions or creating global state.

### Required regression evidence

- Initial values match the system APIs.
- Animator setting changes invalidate the observed value while composed.
- Battery-saver changes invalidate the observed value while composed.
- Disposal unregisters every observer/receiver exactly once.
- Recomposition and context/lifecycle changes do not leak or duplicate registrations.
- Observer callbacks arriving after disposal cannot mutate active UI state.
- Failures to read/register system signals degrade safely and are documented.

The system's live setting changes still require an emulator/device check; unit tests alone cannot prove Android broadcasts and settings observation on supported OS versions.

## 3. Haptics: clarify rate-limit semantics before touching dispatch

Current `MotionHaptics.perform` advances `HapticToken.last` before checking the system feedback setting and before calculating whether the final intensity is effectively zero. Thus a suppressed event can consume the token's minimum-gap interval.

This is currently an observable behavior, but the source does not establish whether it is intentional. Recommended contract for owner review:

- A disabled system feedback setting should not consume a token's rate-limit window.
- A computed intensity at or below the existing dispatch threshold should not consume it.
- Once a real dispatch attempt is made, the rate-limit timestamp should advance even if primitive dispatch fails and the view fallback is attempted. This prevents repeated failed dispatch attempts from flooding the fallback path.
- Preserve per-token rate limiting and current fallback behavior unless separate evidence demonstrates a defect.

Do not change this behavior in this design-only batch. Before implementation, add focused tests for disabled feedback, zero intensity, rate-limited repeat, unsupported primitive fallback, and dispatch failure fallback. Keep any platform seam internal and production-meaningful; do not add public hooks solely for tests.

## 4. Scope and sequencing

1. Complete deterministic ambient-clock ticker coverage and verify lifecycle cancellation/re-entry.
2. Implement the internal system-motion observer and focused lifecycle/disposal tests.
3. Clarify and test haptic rate-limit behavior before making the smallest implementation change.
4. Add a toolbar reduced-motion rendering/interaction test only after the live signal behavior is stable.
5. Run one coherent verification batch after the implementation batch is complete.

No public API, dependency, component, platform target, consumer, CI workflow, or existing motion contract is changed by this note.


## 5. Implementation progress — ambient clock

Merged in PR #29 (implementation originated at `344c02d`; JVM tests in `motion/src/test/kotlin/io/github/information89/motion/AmbientClockTickerTest.kt`, JUnit 5, no new dependencies or instrumentation setup):

- inactive state requests no frames; state-driven activation; deactivation cancels the pending request;
- cadence on a virtual-time vsync clock: 30 fps on 60 Hz and 120 Hz → 30 ± 1 ticks per second; 60 fps on 60 Hz → 60 ± 1;
- rapid true/false/true toggling never ticks faster than the cap (within the 1 ms tolerance);
- a replaced `running` lambda is honored.

Cadence result before the fix (the earlier delay-per-frame loop): 20, 24 and 30 ticks per second respectively, and the toggling test failed. After the fix all eight tests pass.

Still not covered: lifecycle STOP/RESUME integration and wall-clock phase after resume (they live in `rememberAmbientClock`, which needs a Compose host). No instrumentation, emulator, device, TalkBack, or physical-haptics result is claimed here.
