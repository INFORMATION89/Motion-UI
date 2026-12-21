# Motion

A motion and interaction framework for Jetpack Compose apps, kept as a research and reference implementation.

**Status:** frozen since 2026-12-07. New framework development and the 1.0 roadmap are stopped. For new app work, use native Compose, Material 3 and reviewed specialized libraries instead. The [owner-approved decision](docs/FRAMEWORK_FREEZE.md) explains why. The setup steps below describe the retained code and are not a recommendation to adopt it.

## What it does

- **Motion behavior:** spring tokens, retargeting, interruption and velocity continuity.
- **Gesture mechanics:** drag, catch, release projection, velocity handoff and rubber-banding.
- **Reusable interactions:** morphing surfaces, page movement, dials, reveal choreography and related interaction state.
- **Motion feedback:** semantic haptic primitives, ambient motion scheduling and reduced-motion support.

The code has two layers. **Motion Core** (`:motion`) owns reusable motion and interaction behavior. **Motion UI** (`:motion-ui`) is an optional component layer on top of Core, and it doesn't replace Material 3 or specialized UI libraries. It currently provides an app-configurable Material 3 theme and semantic shape, spacing and surface-material tokens (MOT0.3A, merged). The MOT0.3B animated toolbar is only exercised in an internal Motion Lab spike, and no public toolbar API is stable. Neither layer depends on an app's screens, themes or business logic. See [the framework overview](docs/FRAMEWORK_OVERVIEW.md) for what belongs in Core, Motion UI, Compose, other libraries and app code.

**Motion Lab** (`:motion-lab`) is the maintained standalone sample app; the old prototype source tree has been removed. It has Components and Interactions tabs, follows the system light or dark appearance, and demonstrates spring and release, morph, page, dial, edge blur and semantic haptics. Morph and page movement have opt-in comparisons driven by shared input, and the haptics page has a temporary intensity control.

## Use

Motion isn't published to Maven. Apps consume it from source through a Gradle composite build.

Add the repository as a submodule:

```bash
git submodule add https://github.com/INFORMATION89/Motion-UI.git motion
```

In the consuming project's `settings.gradle.kts`:

```kotlin
includeBuild("motion") {
    dependencySubstitution {
        substitute(module("io.github.information89:motion"))
            .using(project(":motion"))
    }
}
```

Then add the dependency to the app or library module:

```kotlin
dependencies {
    implementation("io.github.information89:motion")
}
```

Clone the app with `git clone --recurse-submodules <app-repository-url>`, or run `git submodule update --init --recursive` in an existing clone. Pin the submodule to a tested Motion commit, not an unverified branch tip.

## Platforms

Android only. The library targets Android 10 (API 29) and builds with compile SDK 37 and JDK 21. iOS, Windows, macOS and Linux aren't supported. [Platform support and integration](docs/PLATFORM_SUPPORT.md) covers the Android setup and what future targets would need.

## Documentation

| If you want to… | Read |
| --- | --- |
| Understand the framework | [Scope and responsibilities](docs/FRAMEWORK_OVERVIEW.md) · [Motion principles](docs/MOTION.md) · [Morph design study](docs/MORPH_STUDY.md) |
| Use the code | [Library API](motion/README.md) · [Motion UI theme and tokens](motion-ui/README.md) · [Motion Lab build guide](motion-lab/README.md) · [AI adoption guide](docs/AI_CONSUMER_ADOPTION.md) |
| See the history | [Roadmap to 1.0](docs/MOTION_ROADMAP.md) · [MOT0.2 plan](docs/MOT0.2_PLAN.md) · [MOT0.3A plan](docs/MOT0.3A_PLAN.md) · [MOT0.3B toolbar plan](docs/MOT0.3B_TOOLBAR_PLAN.md) · [MOT0.3B spike](docs/MOT0.3B_TOOLBAR_SPIKE.md) · [Legacy prototype disposition](docs/LEGACY_PROTOTYPE_DISPOSITION.md) |
| Change the code | [AGENTS.md](AGENTS.md) · [Project rules](docs/RULES.md) · [AI usage and cost policy](docs/AI_USAGE_POLICY.md) · [Claude Code guide](docs/agent-guides/CLAUDE_CODE_USAGE.md) · [ChatGPT Free starter](docs/agent-guides/CHATGPT_FREE_STARTER.md) |

## Development

From the repository root (use `gradlew.bat` on Windows):

```bash
./gradlew spotlessCheck
./gradlew :motion:testDebugUnitTest
./gradlew :motion:assembleRelease
./gradlew :motion-ui:testDebugUnitTest
./gradlew :motion-ui:assembleRelease
./gradlew :motion-lab:assembleDebug
```

Install the sample on a connected device or emulator with `./gradlew :motion-lab:installDebug`.

Check CI on the exact PR head before relying on a result. Emulator and physical-device behavior, TalkBack, contrast and real vibration are still unverified.

## License

[Apache License 2.0](LICENSE).
