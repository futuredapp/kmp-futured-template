import app.futured.kmptemplate.gradle.configuration.ProjectSettings
import org.gradle.api.tasks.testing.logging.TestExceptionFormat

plugins {
    kotlin("jvm")
}

kotlin {
    jvmToolchain(ProjectSettings.Kotlin.JvmToolchainVersion)
}

dependencies {
    testImplementation(libs.futured.lint.konsistRules)
    testImplementation(platform(libs.junit.bom))
    testImplementation(libs.junit.jupiter)
    testRuntimeOnly(libs.junit.platform.launcher)
}

tasks.test {
    useJUnitPlatform()
    // Konsist holds the whole codebase in memory, which outgrows the 512 MB default in a large project.
    maxHeapSize = "1g"
    // Konsist reads the source files of the other modules. Declare them, or the test stays UP-TO-DATE after they change.
    inputs.files(
        fileTree(rootDir) {
            include("**/*.kt", "**/*.kts")
            exclude("**/build/**", "**/.gradle/**")
        },
    ).withPathSensitivity(PathSensitivity.RELATIVE).withPropertyName("konsistSources")
    testLogging {
        events("failed")
        exceptionFormat = TestExceptionFormat.FULL
    }
}
