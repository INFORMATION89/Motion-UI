# Continue

Working handoff for the next session. Keep it synchronized with live branches, pull requests, CI and remaining tasks. Detailed prompts live in [docs/CHATGPT_HANDOFF.md](docs/CHATGPT_HANDOFF.md).

**The owner is not a programmer.** Agents make technical decisions within the approved scope. Ask the owner only product questions, in plain language with options, pros and cons. See "Working with the owner" in [AGENTS.md](AGENTS.md).

## Read first

1. [Agent instructions](AGENTS.md), [project rules](docs/RULES.md) and [AI usage policy](docs/AI_USAGE_POLICY.md).
2. [MOT0.3B toolbar contract](docs/MOT0.3B_TOOLBAR_PLAN.md) and the [Opus review, 2026-11-28](docs/reviews/OPUS_REVIEW_2026-11-28.md).
3. [Task queue and session prompts](docs/CHATGPT_HANDOFF.md).
4. When needed: [framework overview](docs/FRAMEWORK_OVERVIEW.md), [platform support](docs/PLATFORM_SUPPORT.md), [Motion UI API](motion-ui/README.md), [Core API](motion/README.md).

## Guardrails

- Motion is an independent Android / Jetpack Compose framework. `:motion-ui` is optional and depends on `:motion`; Core never depends on UI.
- Applications own branding, domain, screens, routing and product behavior. Never name or copy a consuming app, or copy third-party source or assets.
- Material 3 is the source for standard controls, typography and accessibility semantics. No Haze until separately reviewed.
- Android API 29+, compile SDK 37, JDK 21. iOS and desktop are not supported.
- Work on a focused branch and use a draft PR. Do not push development work directly to `main`.
- Keep one coherent multi-file batch per commit and normally one full CI run per batch. The docs-only fast path still reports the required `build` check.
- Do not merge, release, publish, tag, or update a consumer's pinned dependency without explicit owner authorization.
- Cloud sessions use the personal **Motion-UI** environment (Android SDK preinstalled; Gradle limited to one worker to avoid proxy rate limits).

## State (2026-11-29)

`main` is at `667fd70` (full SHA: `667fd705ff4dab4124579c2828d1cc1e3cfc18ad`). Three pull requests are open: #33 (this documentation refresh), #34 (architecture audits), and #35 (finite-input validation).

| PR | Work | State |
|---|---|---|
| #35 | M2-4 finite-input validation | Open; review follow-up fixes stiffness underflow; new commit `ef25f6f` awaits CI |
| #34 | Architecture and runtime audits | Open; documentation-only; prior Build and PR hygiene checks passed |
| #33 | Handoff and milestone status sync | Open; this PR refreshes its own stale handoff state |
| #32 | Owner/agent collaboration rules | Merged; current `main` head |
| #31 | Docs-only CI fast path and PR hygiene | Merged |
| #30 | Handoff and README status sync | Merged |
| #29 | Core AmbientClock cadence and inactive-frame scheduling | Merged; Opus O2 review complete |
| #28 | AI policy, roadmap, toolbar review and handoff docs | Merged |
| #26 | Motion Lab toolbar prototype and tests | Merged |
| #25 | MOT0.3B reusable toolbar contract | Merged |
| #13 | MOT0.3A Motion UI theme/token foundation | Merged |

Latest required Build workflow: [run #46158617816](https://github.com/INFORMATION89/Motion-UI/actions/runs/46158617816), **success** on `667fd70`. The PR #32 Build and PR hygiene checks also passed before merge.

MOT0.1, MOT0.2 and MOT0.3A are complete. MOT0.3B's behavioral contract is accepted and the internal Lab prototype is merged. The **public toolbar API does not exist yet**; M1-1/O3 is the next design task.

The merged prototype already includes the small S5 corrections reviewed in the source: committed selection uses `settledPage`; reduced motion comes from Core's `rememberReducedMotion()`; the context action exposes its pinned state; zero-width layout samples are ignored; and geometry tests cover excluded/disabled tab IDs. The larger B1/B3 animation/layout issues remain part of O3.

PR #29 contains the AmbientClock cadence fix and JVM tests. The optional S8 frame-skipping assertion is not a blocker. Lifecycle STOP/RESUME and wall-clock-phase integration coverage remain untested as recorded in the runtime design notes.

## Next steps

1. **M2-4 — tier S:** PR #35 contains finite-input validation. The review follow-up now rejects Float stiffness underflow and adds regression tests; wait for exact-head CI and review before treating M2-4 as complete.
2. **M2-5 — tier S:** add deterministic tests for the remaining untested public Core APIs listed in the roadmap.
3. **M1-1 / O3 — Opus 5.5:** design the smallest public toolbar API and produce an API document plus type sketch. Include B1 settle hand-off from current geometry and B3 same-pass measurement/placement. Respect the already-decided Q4 pointer tracking and Q5 direct far jumps. Do not implement the public API until the design is reviewed.
4. **S3 — tier S:** extract the five research/audit documents from `fix/mot03b-pointer-injection-scope` into a separate docs-only PR. Keep the PR consumer-neutral and do not bring over the unrelated Core or toolbar code.
5. After O3, complete the API review gate, then implement M1-3 through M1-5 in a focused draft PR. Keep Motion Lab as a consumer of the public API.

No code change should be started for O3 by a tier-H/F agent: the repository policy reserves public API design for Opus. The owner has already decided Q1–Q6; no immediate product decision is blocking the next task.

## Haiku tasks (tier H)

Mechanical and easy to verify. Use Haiku 5.5, or ChatGPT Free for F-eligible tasks when Haiku is not used. Edit only facts checked against GitHub.

| ID | Task | F-eligible | Status / done when |
|---|---|---|---|
| H1 | PR #26 verification description | Yes | **Done 2026-11-28.** Description-only update; exact run and review evidence recorded. |
| H3 | Refresh state after each merge or close | Yes | **Updated 2026-11-29.** State refreshed to include open PRs #33–#35 and their current review/CI state. |
| H6 | Align README component list with framework overview | Yes | **Done 2026-11-28.** |
| H7 | Correct #29 test comment and design-note CI status | No | **Done 2026-11-28** on #29; commit `7dcae66`. |
| H8 | Inventory every remote branch, PR association and last commit date | Yes | **Done 2026-11-28.** Inventory reported to owner; no branches deleted. |
| H9 | Audit #28 documentation links, policy section references and cited task IDs | Yes | **Done 2026-11-28.** Checked all 13 changed files: no broken relative links, missing policy section references or missing task IDs. |

## Deferred validation

Emulator and physical-device behavior, TalkBack traversal, contrast inspection, RTL visual inspection, large font scaling, live reduced-motion preference changes, real-display cadence and physical haptics remain **NOT TESTED** until run on the relevant supported environments. CI emulator tests run with animations disabled and do not replace these checks.
