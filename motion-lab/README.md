# Motion Lab

> **Retained research reference.** Under the [framework freeze](../docs/FRAMEWORK_FREEZE.md), the Lab may be repurposed for scoped native-first experiments, but no new implementation or completion of the framework showcase is authorized.

A standalone Android sample app for exploring the public Motion API. It is a standalone consumer of Motion Core and does not define the optional `:motion-ui` component library.

## Build and install

From the repository root:

```bash
./gradlew :motion-lab:assembleDebug
./gradlew :motion-lab:installDebug
```

Use `gradlew.bat` on Windows.

## Current demonstrations

- **Springs and release:** compare Motion spring tokens, then drag and release a MotionValue.
- **Morph:** open a surface from its measured source anchor, scrub it closed with a drag, or compare the container morph with Compose's default `AnimatedVisibility`.
- **Page movement:** swipe pages with Motion's spring fling, or compare Motion's `springToPage` with Compose's default pager animation. The comparison sends the same selected destination to both previews.
- **Dial:** drag, flick, and snap a dial across a finite range.
- **Haptics:** try the nine semantic Motion feedback tokens and tune their global intensity. Intensity resets to 100% when leaving the page; unsupported primitives use Android view feedback.
- **Scroll edge blur:** explore progressive blur and fade at the edges of a horizontal list.

The slow-motion slider scales springs started after the setting changes. The Lab resets `MotionTime.scale` when its root composition is disposed.

The app uses neutral Material 3 components and generic content. Android 10 / API 29 is the current minimum. Physical-device and emulator behavior should be treated as `NOT TESTED` / `DEFERRED` until actually exercised; a successful CI build is not a device validation.
