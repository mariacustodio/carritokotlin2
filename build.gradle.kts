plugins {
    kotlin("jvm") version "1.9.24"
    application
}

repositories { mavenCentral() }

dependencies {
    implementation(kotlin("stdlib"))
    testImplementation(kotlin("test"))
}

kotlin { jvmToolchain(17) }

application {
    // Si tu Main.kt NO tiene 'package' arriba:
    mainClass.set("MainKt")
    // Si tuviera 'package app', usa: mainClass.set("app.MainKt")
}
