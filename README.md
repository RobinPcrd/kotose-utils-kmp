# Kotose Utils KMP

Kotlin Multiplatform utilities: a Compose-free text type for shared code, and serializable resources for
Compose Multiplatform.

## Modules

| Module                                         | Description                                                                         |
|------------------------------------------------|-------------------------------------------------------------------------------------|
| [kotose-resources](kotose-resources/README.md) | Serializable Compose resource management (`StrRes`, `PlatformStrRes`)               |
| [kotose-core](kotose-core/README.md)           | Text as a key plus arguments (`TextRes`), Android context extensions. No Compose    |

## Installation

```kotlin
// Resources (StrRes, PlatformStrRes, serialization)
implementation("io.github.robinpcrd:kotose-resources:<VERSION>")

// TextRes and Android context extensions, no Compose
implementation("io.github.robinpcrd:kotose-core:<VERSION>")
```

## Platforms

| Platform                        | kotose-core | kotose-resources |
|---------------------------------|-------------|------------------|
| Android SDK 24+                 | yes         | yes              |
| JVM (desktop)                   | yes         | yes              |
| iOS arm64, simulatorArm64       | yes         | yes              |
| tvOS arm64, simulatorArm64      | yes         | no               |
| JavaScript (browser, Node.js)   | yes         | no               |

## Quick Start

### Text keys (kotose-core)

`TextRes` carries text as a resource key plus arguments, or as raw text. It has no Compose dependency, so
presenters and state can use it on every target, and each platform resolves the key with its own resources.

```kotlin
val title = StringKey("episode_title").toTextRes(3, "Pilot") // Key with args Num(3), Str("Pilot")
val count = PluralKey("episodes").toTextRes(quantity = 5, 5) // Plural with quantity 5, args Num(5)
val raw = "Hello".toTextRes()                                // Raw("Hello")
```

Arguments convert as follows: `Int` and `Long` become `TextArg.Num`, a `TextRes` becomes `TextArg.Nested`, anything
else becomes `TextArg.Str` with its `toString()`. All types compare by value.

### Resources (kotose-resources)

```kotlin
// Setup (once, at app init)
KotoseUtils.setup {
    androidContext(context) // Android only - enables getStringSuspend()
    stringResourceResolver { key -> Res.allStringResources[key] }
    pluralStringResourceResolver { key -> Res.allPluralStringResources[key] }
}

// Create resources
val text = "Hello".toStrRes()
val compose = Res.string.app_name.toStrRes()
val android = R.string.greeting.toStrRes()  // Android only

// Resolve in Composable
@Composable
fun Greeting(strRes: StrRes) {
    Text(strRes.getStringOrEmpty())
}
```

See module READMEs for detailed usage.

## Contributing

See [CONTRIBUTING.md](CONTRIBUTING.md) for build, test, and contribution guidelines.

## License

```
Copyright 2025-present Robin PICARD and contributors.
Licensed under the Apache License, Version 2.0.
```

---

Originally created at [PandaLab](https://www.pandalab.fr/).
