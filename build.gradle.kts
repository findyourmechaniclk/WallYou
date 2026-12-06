val rootGroupName by extra { "io.github.you-apps" }

val rootVersionName by extra { "17.1" }
val rootVersionCode by extra { 43 } // only required by Android app, not by library

buildscript {

}

plugins {
    id("com.android.application") version "9.2.1" apply false
    id("com.android.library") version "9.2.1" apply false
    id("org.jetbrains.kotlin.plugin.compose") version "2.4.20" apply false
    id("org.jetbrains.kotlin.plugin.serialization") version "2.4.20" apply false
    kotlin("android") version "2.2.10" apply false
    id("org.jetbrains.kotlin.jvm") version "2.4.20" apply false
    id("com.google.devtools.ksp") version "2.3.12" apply false
    id("com.vanniktech.maven.publish") version "0.37.0" apply false
}