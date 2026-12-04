pluginManagement {
    // The shared Gradle gates are an included build, copied from binge-ci at de44a7c (v1.0.59) and frozen there.
    // Fixes made in binge-ci afterwards have to be copied in by hand. Its plugins are applied by id with no version.
    includeBuild("build-logic/binge-ci-gates")

    repositories {
        // Google first, for its own groups: the Android Gradle plugin is published only there, and asking Central
        // first for it fails the build outright when Central answers 429.
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        // Google's mirror of Maven Central, asked before Central. Shared build hosts (CI runners, cloud agent sessions)
        // are rate-limited by Central and get 429s mid-build, and Gradle treats a 429 as a failure rather than a miss,
        // so the build stops even when a later repository has the artifact. Anything the mirror lacks falls through.
        maven("https://maven-central.storage-download.googleapis.com/maven2/") { name = "MavenCentralMirror" }
        // The portal before Central: some plugins (ktlint's, for one) are published only there, and a 429 from
        // Central would fail the build before the portal was asked.
        gradlePluginPortal()
        mavenCentral()
    }
}

dependencyResolutionManagement {
    repositoriesMode = RepositoriesMode.FAIL_ON_PROJECT_REPOS
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        // The same mirror, ahead of Central, for the same reason as above.
        maven("https://maven-central.storage-download.googleapis.com/maven2/") { name = "MavenCentralMirror" }
        mavenCentral()
    }
}

rootProject.name = "binge-companions"

// The gates are also a regular included build so the root `check` can run their tests; see build.gradle.kts.
includeBuild("build-logic/binge-ci-gates")

// The two published modules are named for their artifact ids (#183): a composite build substitutes
// `group:projectName`, so a consumer's `io.github.scottcooper92:binge-companion-sdk` resolves here. The
// directories keep their short names.
include(":binge-companion-contracts")
include(":binge-companion-sdk")
include(":binge-companion-kit")
project(":binge-companion-contracts").projectDir = file("contracts")
project(":binge-companion-sdk").projectDir = file("sdk")
project(":binge-companion-kit").projectDir = file("kit")
include(":detekt-rules")
include(":minify-check")
