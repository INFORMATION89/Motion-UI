# MOT0.3B — Toolbar implementation spike

## Status

Internal Motion Lab prototype, merged into `main` through PR #26 on 2026-11-28. This remains an experiment to validate the contract before designing a public API for `:motion-ui`; it is not a supported reusable component and must not be consumed by another application.

## Scope

The spike exercises the same interaction model under two visual profiles without changing Motion Core or introducing a public toolbar API:

- Material 3 Expressive-oriented appearance using the active Material 3 color scheme.
- App-defined appearance reading Motion UI semantic surface and shape tokens.
- Stable tab IDs and consumer-controlled selected destination.
- Host-driven visual progress represented by `fromTabId`, `toTabId`, and a bounded fraction.
- Measured, variable-width indicator geometry and label expansion/collapse.
- Optional long-press drag selection, cancellation, and a consumer selection request.
- Optional contextual Pin/Unpin action and semantic haptic feedback.
- A single contextual-action Button target with a connecting Canvas morph that narrows/retracts as the action detaches; there is no second focusable connector or duplicate action node.
- Horizontal overflow with selected-tab visibility management and auto-scroll when a long-press drag enters the viewport edge zones; scroll direction is mirrored for RTL.
- Strict single-tab-stop focus: only the current tab can receive focus, arrow keys transfer focus and request selection, and the visible focus indicator follows the active tab. Directional keys map to logical order in LTR and RTL.
- Core's `rememberReducedMotion()` used as the Motion Lab reduced-motion signal; it currently snapshots the Android animator preference rather than observing live changes.

The pager and destination data belong to Motion Lab. The prototype does not make Motion UI own navigation or a pager state.

## Implementation boundaries

- `ToolbarPrototype.kt` is sample-only UI and depends on existing Motion Core and Motion UI APIs.
- `ToolbarGeometry.kt` contains sample-owned pure progress, geometry, pointer-coordinate conversion, and edge-scroll helpers. It validates finite progress, stable endpoint IDs, adjacency, and measured bounds.
- `ToolbarGeometryTest.kt` contains 18 JVM tests covering endpoint validation, reverse progress, variable-width interpolation, missing geometry fallback, nearest-tab selection, keyboard navigation/wrap-around, duplicate IDs, disabled/excluded tabs, LTR/RTL coordinate conversion, edge acceleration, and invalid frame inputs.
- `ToolbarPrototypeUiTest.kt` contains 17 Compose UI tests covering controlled selection, host progress, drag completion/cancellation, semantics, contextual-action target behavior, and keyboard focus in LTR/RTL.
- No new dependency is added. The Motion Lab module reuses the repository's existing test bundle.
- CI now runs `:motion-lab:testDebugUnitTest` as well as its debug build.

## Known limitations to resolve during review

- The connector morph and single-target structure are implemented in the sample. Automated tests exercise pointer input at the trailing edge of the adjacent final tab and direct pointer activation of the action in both attached and detached states; transition timing and device-level hit-target behavior still need manual validation.
- Edge auto-scroll uses a quadratic velocity ramp in a 48 dp edge zone, is capped at 900 dp/s, clamps frame delta to 50 ms, and mirrors scroll direction in RTL. Narrow viewport behavior and gesture competition still require manual review.
- The tabs use strict single-tab-stop focus with directional arrow navigation and a visible outline. TalkBack traversal, focus appearance, keyboard hardware behavior, and focus recovery while tabs are reordered/removed still require manual validation.

- Visual comparison uses existing Material 3 colors and Motion UI theme tokens; it is not yet a finalized style interface.
- Core's `rememberReducedMotion()` supplies the sample's reduced-motion value. The helper currently snapshots the animator setting; live preference changes while the screen remains open need a lifecycle/manual check.
- Physical haptic output, contrast, RTL rendering, large font scale, live reduced-motion preference changes, emulator/device interaction, and rapid gesture interruption remain unverified until exercised.

## Verification

- PR #26 merged on 2026-11-28. The pointer-injection test correction was isolated in commit `956f044`; CI run #222 passed both the fast checks and API 35 instrumentation on `6812d7d`.
- The merged PR head was `3aa0dc0`. The subsequent code-bearing main push after the merge passed Build run [#46157174787](https://github.com/INFORMATION89/Motion-UI/actions/runs/46157174787) on `109b4e3`.
- The current `main` head is `667fd70`. Its Build run [#46158617816](https://github.com/INFORMATION89/Motion-UI/actions/runs/46158617816) was documentation-only: Gradle steps and the emulator job were skipped. Do not describe it as a fresh code test.
- The source currently contains 18 geometry JVM tests and 17 Compose UI tests. The public API does not exist; B1 (settle hand-off) and B3 (same-pass measurement/placement) remain for O3.
- Automated CI does not establish TalkBack, focus appearance, visual contrast, RTL rendering, large font scale, dynamic reduced-motion behavior, haptic output, or physical-device interaction.

## Exit criteria

1. Keep CI passing on any subsequent code or documentation commit.
2. Review confirms that host progress never commits navigation state and cannot move the indicator for invalid/non-adjacent endpoints.
3. Compose UI tests cover controlled tab callbacks, roving focus, action semantics, adjacent-tab pointer hit-testing, and drag release/cancel.
4. Manual review exercises forward/reverse swipes, rapid retargeting, drag release/cancel, edge auto-scroll, both styles, reduced motion, RTL, narrow widths, TalkBack, and font scaling using `docs/MOT0.3B_MANUAL_VALIDATION.md`.
5. Public API design may proceed from this prototype and the O3 review. Complete the manual checks before acceptance and sign-off; do not treat the prototype's CI result as device or accessibility validation.

Do not treat a green CI run as proof of visual, accessibility, haptic, or physical-device validation.
