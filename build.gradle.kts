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

// The vendored gates' own tests and `validatePlugins` run under the root `check`, so `build` covers them. They run as a
// separate build, not as a regular included build: that would offer `binge.gates:gradle-plugins` to every composite
// that includes this repository, and a consumer that supplies its own copy then fails with "not unique in composite".
val gatesCheck by tasks.registering(GradleBuild::class) {
    description = "Runs the vendored gates' own tests and plugin validation."
    dir = file("build-logic/binge-ci-gates")
    tasks = listOf("check")
}

tasks.named("check") {
    dependsOn(gatesCheck)
}
