val rootVersionName: String by rootProject.extra
val rootGroupName: String by rootProject.extra

version = rootVersionName
group = rootGroupName

plugins {
    id("java-library")
    id("org.jetbrains.kotlin.jvm")
    id("kotlinx-serialization")
    id("com.vanniktech.maven.publish")
}
java {
    sourceCompatibility = JavaVersion.VERSION_11
    targetCompatibility = JavaVersion.VERSION_11
}
kotlin {
    compilerOptions {
        jvmTarget = org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_11
    }
}

dependencies {
    // Retrofit
    implementation("com.squareup.retrofit2:retrofit:3.0.0")
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.9.0")
    implementation("com.jakewharton.retrofit:retrofit2-kotlinx-serialization-converter:1.0.0")
    implementation("com.squareup.okhttp3:logging-interceptor:5.0.0")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.10.2")
    implementation("com.fleeksoft.ksoup:ksoup:0.2.6")
}

mavenPublishing {
    publishToMavenCentral()

    signAllPublications()

    coordinates(group.toString(), "wallpaper-apis", version.toString())

    pom {
        name = "Wallpaper APIs"
        description = "Kotlin library for fetching wallpapers from different websites."
        inceptionYear = "2026"
        url = "https://github.com/you-apps/WallYou"
        licenses {
            license {
                name = "GPL-3.0"
                url = "https://www.gnu.org/licenses/gpl-3.0.txt"
                distribution = "https://www.gnu.org/licenses/gpl-3.0.txt"
            }
        }
        developers {
            developer {
                id = "you-apps"
                name = "You Apps"
                url = "https://github.com/you-apps/"
            }
        }
        scm {
            url = "https://github.com/you-apps/WallYou/"
            connection = "scm:git:git://github.com/you-apps/WallYou.git"
            developerConnection = "scm:git:ssh://git@github.com/you-apps/WallYou.git"
        }
    }
}