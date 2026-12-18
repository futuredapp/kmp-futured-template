import app.futured.kmptemplate.gradle.task.LintCheckTask

plugins {
    // Apply plugins at the top level but don't apply to this project
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.kotlin.multiplatform.library) apply false
    alias(libs.plugins.android.test) apply false
    alias(libs.plugins.kotlin.multiplatform) apply false
    alias(libs.plugins.koin) apply false
}

tasks.register<LintCheckTask>("lintCheck") {
    dependsOn(":konsistTest:test")
}
