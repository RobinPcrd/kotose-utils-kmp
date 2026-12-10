# Changelog

All notable changes to this project will be documented in this file.

## [2.0.0] - Unreleased

### Breaking changes

- `kotose-core` no longer depends on Compose (nor on kotlinx-serialization or kotlinx-collections-immutable):
  `commonMain` depends on the Kotlin standard library only.
- `Context.getActivity()` is no longer `@Composable`; call it from any code.

### Added

- `kotose-core`: `TextRes`, text as a resource key plus arguments (`StringKey`, `PluralKey`, `TextArg`) or raw text,
  with `toTextRes()` builders.
- `kotose-core`: tvOS (`tvosArm64`, `tvosSimulatorArm64`) and JavaScript (IR, browser and Node.js) targets.

## [1.0.0] - 2026-02-08

### Initial release
