# kotose-core

Compose-free text type for shared code, and Android context extensions.

Targets: Android, JVM (desktop), iOS, tvOS and JavaScript (browser and Node.js). `commonMain` depends on the
Kotlin standard library only.

## Installation

```kotlin
implementation("io.github.robinpcrd:kotose-core:<VERSION>")
```

## Usage

### Text as a key plus arguments

`TextRes` describes text without resolving it, so presenters and state can carry it on every target. Each
platform resolves the key with its own resources.

```kotlin
val title = StringKey("episode_title").toTextRes(3, "Pilot")
// TextRes.Key(key = StringKey("episode_title"), args = [TextArg.Num(3), TextArg.Str("Pilot")])

val count = PluralKey("episodes").toTextRes(quantity = 5, 5)
// TextRes.Plural(key = PluralKey("episodes"), quantity = 5, args = [TextArg.Num(5)])

val raw = "Hello".toTextRes()
// TextRes.Raw(text = "Hello")
```

| Argument      | Becomes                           |
|---------------|-----------------------------------|
| `Int`, `Long` | `TextArg.Num`                     |
| `TextRes`     | `TextArg.Nested`                  |
| anything else | `TextArg.Str` of its `toString()` |

All types are data classes: they compare by value and print readably.

### Get Activity from Context (Android)

```kotlin
val activity = context.getActivity()
// activity is AppCompatActivity? - walks up ContextWrapper chain
```
