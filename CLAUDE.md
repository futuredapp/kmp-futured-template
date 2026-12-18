# KMP Futured Template Commands and Guidelines

## Common Commands
- `./gradlew clean` - Remove all build artifacts
- `./gradlew lintCheck` - Run ktlint, detekt, Android Lint and Konsist checks (what CI runs)
- `./gradlew lintFormat` - Automatically fix ktlint style issues, then run `lintCheck`
- `./gradlew detekt`, `./gradlew ktlintCheck`, `./gradlew :konsistTest:test` - Run one lint tool
- `cd iosApp && swiftlint lint` - Run SwiftLint (Xcode also runs it on every build)
- `./gradlew test` - Run all tests
- `./gradlew :shared:feature:test` - Run feature module tests
- `./gradlew generateMRcommonMain` - Regenerate shared resources

## iOS-specific Commands
- `cd iosApp/shared/KMP && make build KMP_FRAMEWORK_BUILD_TYPE=debug KMP_BUILD_FLAVOR=dev`
- `./gradlew assembleAndCopyDebugSwiftPackage` - Build debug XCFramework for SPM

## Code Style Guidelines
- **Architecture**: Decompose components with state, events, and navigation
- **Naming**: PascalCase for classes (*Component, *Screen, *UseCase, *ViewState)
- **Error Handling**: Use sealed NetworkError classes and results (Success/Failure)
- **Platform-specific code**: Use .android.kt and .ios.kt suffixes
- **State**: Immutable data classes for state representation
- **Max limits**: 140 char line length, 25 functions per class, 20 per file
- **Lint**: shared Futured lint (`app.futured.lint`). Never edit the team block in `.editorconfig`;
  project overrides go to `.editorconfig` below it, `config/lint-overrides.yml`, `konsistTest` or
  `iosApp/.swiftlint.yml`, each with a `# reason:`. A `@Suppress` or `swiftlint:disable` needs `// reason: …`
  on the line above, and a TODO needs its ticket: `TODO(KMP-123): …`. Template setup steps use `PROJECT-SETUP: …`.
- **Testing**: Required for business logic and data transformations