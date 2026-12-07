# Framework freeze and native-first direction

**Decision:** approved by the owner on 2026-12-07.
**Status:** active policy; the previous framework roadmap is historical, not an execution queue.
**Baseline:** main at `f119245e082571e14a432f3360cc59bbb08f8bab` before this documentation change.

## Decision

Freeze development of Motion as a general-purpose animation and interaction framework. Stop the remaining broad architecture, consolidation and runtime audits, the public toolbar API work, the component expansion and the 1.0 release plan. Do not continue old milestones merely because they were previously approved. Preserve the existing repository, source, tests, prototypes and research under their existing licensing; do not archive the GitHub repository, delete branches, remove code or publish artifacts as part of this decision.

Motion Lab is retained as a potential standalone interaction research and comparison app, not a framework showcase that must reach feature completeness. No new Lab implementation is authorized by this decision.

## Rationale and evidence

The original goal was fluid, interruptible, spring-driven interfaces with expressive geometry and gesture handoff. Modern Jetpack Compose already supplies much of the underlying behavior: animation state, spring retargeting, decay, gesture recognition, shared transitions and layout primitives. Material 3 supplies maintained components and motion schemes; Haze is a candidate for backdrop blur and translucent effects in applications following dependency, license and performance review.

Static review of the baseline found that SpringMorph already uses five Compose Animatable values and custom orchestration; Morph and SpringMorph duplicate parts of rendering and anchor management. The Lab compares the older Morph to AnimatedVisibility rather than a like-for-like shared-bounds transition. These observations do not prove exact native visual parity or performance superiority. The remaining broad audit is canceled because proving every possible substitution is unnecessary for the decision to stop general-purpose framework development.

## Application-first implementation guidance

| Need | Prefer |
|---|---|
| Springs, retargeting, interruption | Compose animation / Animatable |
| Gestures and velocity handoff | Compose Foundation gestures, draggable or anchoredDraggable where suitable |
| Shared geometry and content | SharedTransitionLayout, sharedBounds, sharedElement, AnimatedContent, lookahead/layout APIs as appropriate |
| Standard components and motion tokens | Material 3 / Material 3 Expressive / MotionScheme, when supported by the pinned dependency |
| Shape interpolation | AndroidX Graphics Shapes or native Compose shape facilities |
| Predictive back | AndroidX Activity / Navigation / Compose supported APIs |
| Blur and backdrop effects | Native Compose or a reviewed Haze dependency; platform-specific limitations apply |
| Specialized dial, elastic morph, search, toolbar interaction | Small application-owned implementations only where maintained primitives are insufficient |

References: [Compose animation](https://developer.android.com/develop/ui/compose/animation), [shared element transitions](https://developer.android.com/develop/ui/compose/animation/shared-elements), [gesture handling](https://developer.android.com/develop/ui/compose/touch-input/pointer-input), [shapes](https://developer.android.com/develop/ui/compose/graphics/draw/shapes), [Haze](https://github.com/chrisbanes/haze). These are candidate APIs, not a verified drop-in migration or approval to upgrade dependencies. Verify stability, versions and behavior in the consuming application.

Keep the design research, principles and acceptance criteria: velocity continuity, interruption without jumps, correct gesture ownership, responsive input, reduced motion, accessibility, RTL, and measured rendering performance. Preserve the dial and distinctive search/toolbar/geometry behavior as requirements and reference material, not obligations to ship a reusable framework or copy its code. Respect provenance and licensing when reimplementing.

## Future work gate

Applications own their interactions. Prefer maintained libraries and avoid custom frameworks, speculative abstractions and duplicate animation implementations. Consider extracting a small reusable component only after at least two real application use cases demonstrate the same unmet need, with a documented gap, compatibility and licensing review, acceptance criteria and explicit owner approval. No new framework or migration project is implied.

Existing consumers can retain pinned source temporarily; migration happens independently in each consumer, with compatibility and device validation. This decision does not modify consuming repositories or require immediate removal of their dependencies.

## Outstanding work disposition

At the baseline, open PRs #33 (status sync), #34 (architecture/runtime audit docs), #35 (finite-input validation) remain open. Hold them; do not merge, retarget, close, rerun CI or continue work solely under the old roadmap. Existing changes and review findings remain available as reference; any narrowly scoped maintenance or security exception requires explicit approval. No release, tag, GitHub archival, source deletion or branch cleanup is authorized. Do not trigger routine framework CI during the freeze; preserve existing workflows for any later authorized maintenance.

The prior roadmap, handoff, audit and design documents remain historical records. This decision supersedes instructions in those documents to resume development, expand APIs or complete the audit.
