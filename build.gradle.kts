plugins {
    base
    alias(libs.plugins.kotlin.jvm) apply false
    alias(libs.plugins.protobuf) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.ktlint) apply false
    alias(libs.plugins.detekt) apply false
    alias(libs.plugins.kover) apply false
}

// The vendored gates' own tests and `validatePlugins` run under the root `check`, so `build` covers them. An included
// build's tasks are not part of the root build otherwise, and nothing here would run them.
tasks.named("check") {
    dependsOn(gradle.includedBuild("binge-ci-gates").task(":check"))
}
