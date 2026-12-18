/*
This is a Precompiled Script Plugin that unifies lint
configuration across multiple Gradle modules in the project.

https://docs.gradle.org/current/userguide/custom_plugins.html#sec:precompiled_plugins

The Futured lint plugin sets up ktlint and detekt with the shared Futured team config:
https://github.com/futuredapp/ftrd-coding-agent-lint-rules
Project overrides live in `.editorconfig` (below the team block) and `config/lint-overrides.yml`.
 */

plugins {
    id("app.futured.lint")
}
