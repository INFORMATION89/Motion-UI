# ChatGPT handoff — 2026-11-29

**Current baseline:** `main` at `667fd705ff4dab4124579c2828d1cc1e3cfc18ad`. Three PRs are open: #33 (handoff/status sync), #34 (architecture audits), and #35 (M2-4 finite-input validation). The latest required Build workflow on `main` passed on this exact SHA: [run #46158617816](https://github.com/INFORMATION89/Motion-UI/actions/runs/46158617816). PR #35's review follow-up is on commit `ef25f6f` and awaits exact-head CI.

Read [AGENTS.md](../AGENTS.md), [RULES.md](RULES.md), [CONTINUE.md](../CONTINUE.md), [AI_USAGE_POLICY.md](AI_USAGE_POLICY.md) and the [Opus review](reviews/OPUS_REVIEW_2026-11-28.md) before work. Finding IDs (A1, B4, etc.) refer to that review.

## Ground rules

- Motion is an independent, consumer-neutral Android / Jetpack Compose framework. Do not introduce consumer source, assets, branding, theme, domain models, or navigation.
- `:motion-ui` depends on `:motion`; Core never depends on UI. Do not claim iOS or desktop support.
- Work on a focused branch and use a draft PR. Do not push development work directly to `main`.
- Keep changes atomic. One coherent multi-file batch per commit; normally one full CI run on the final PR head. Docs-only changes use the verified fast path.
- Do not merge, release, tag, or update consumer dependencies without explicit owner authorization.
- Device, TalkBack, contrast, RTL visual, large-font, reduced-motion live-setting and physical-haptics checks remain **NOT TESTED** unless actually performed.
- Use the model/tool tiers in [AI_USAGE_POLICY.md](AI_USAGE_POLICY.md). Tier O work stays with Opus; do not silently downgrade public API design.

## Completed work

| Task | Evidence / state |
|---|---|
| S1 / B0 | **Done.** PR #26 received only the required test fix; CI run #222 passed. |
| S2 / A1–A4 | **Done.** PR #29 merged; cadence fixed and deterministic JVM tests added. Opus O2 review completed. |
| S5 / B4, B6 | **Done in merged PR #26.** Settled-page selection, Core reduced-motion input, context-action state description, zero-size bounds guard, and excluded-tab geometry tests are present on `main`. |
| S6 / Q3 | **Done.** Docs-only changes skip expensive jobs with job-level conditions; required `build` still reports. |
| S7 / B7 | **Done.** Documentation conflicts were resolved before #26 merged. |
| H1, H3, H6, H7 | **Done.** See [CONTINUE.md](../CONTINUE.md). |
| Q1–Q6 | **Decided.** In particular, drag tracks the finger (Q4) and programmatic far jumps go directly to the target (Q5). |

The old session prompts for S2 and S5 are superseded by the merged PRs; do not repeat them.

## Remaining task queue

### Tier O — Opus 5.5

| ID | Task | Status |
|---|---|---|
| O1 | Cross-repository CI/documentation audit from the closed #15 brief | Pending; this repository-only review did not cover the other repositories. |
| O3 / M1-1 | Design the smallest public toolbar API. Resolve B1 settle hand-off and B3 same-pass measurement/placement. Produce an API document and type sketch. | Pending. Public API design must remain with Opus. |

### Tier S — Sonnet or balanced coding model

| ID | Task | Status |
|---|---|---|
| S3 | Extract the five research/audit docs from `fix/mot03b-pointer-injection-scope` into a separate docs-only PR; scrub consumer names and leave unrelated code behind. | Pending. |
| M2-4 | Add finite-input validation and failing-first tests for MotionSpring, DialScale, EdgeBand and MorphStyle; consolidate internal `requireFinite`. | Implemented in PR #35; review follow-up for stiffness underflow is committed as `ef25f6f`; exact-head CI pending. |
| M2-5 | Add deterministic tests for the currently untested public Core APIs listed in [the roadmap](MOTION_ROADMAP.md). | Next Core task after M2-4 review/CI is green; can run alongside M1. |
| S8 | Optional assertion that AmbientClock actually skips frames while running. | Optional; not a blocker. |

### Tier F — ChatGPT Free

- Bounded documentation, plain-language explanations, PR text and clarity reviews only.
- Do not take Tier O work. Tier S work requires an explicit owner assignment and must follow the project policy.

## Owner decisions

Q1–Q6 are decided in the 2026-11-28 handoff. No immediate owner decision blocks O3. Later product decisions remain M2-2 (breaking Core API cleanup), M3/M4 component appearance and behavior, M7 optional glass, and the final device/release sign-off.

## Verification discipline

For each task, state the changed modules, acceptance criteria, smallest checks and CI budget before testing. Do not weaken tests or required coverage. Reuse passing evidence only when the relevant code, dependencies and configuration are unchanged. Report the exact tested SHA, workflow run and anything not tested.
