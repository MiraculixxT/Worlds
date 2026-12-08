plugins {
    `kotlin-dsl`
}

// buildSrc has its own settings, so the root `pluginManagement` repositories do not reach it.
repositories {
    mavenCentral()
    gradlePluginPortal()
    maven("https://maven.fabricmc.net/") { name = "Fabric" }
    maven("https://maven.neoforged.net/releases") { name = "NeoForged" }
}


dependencies {
    implementation("org.jetbrains.kotlin.jvm:org.jetbrains.kotlin.jvm.gradle.plugin:2.5.0")
    implementation("org.jetbrains.kotlin.plugin.serialization:org.jetbrains.kotlin.plugin.serialization.gradle.plugin:2.5.0")
    implementation("net.fabricmc:fabric-loom:1.19.7")
    implementation("net.neoforged.moddev:net.neoforged.moddev.gradle.plugin:2.0.150")
    implementation("io.github.dexman545.outlet:io.github.dexman545.outlet.gradle.plugin:1.8.+")
    implementation("com.modrinth.minotaur:Minotaur:2.+")
    implementation("net.darkhax.curseforgegradle:CurseForgeGradle:1.3.+")
}
