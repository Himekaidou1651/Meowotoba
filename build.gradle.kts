plugins {
    id("org.jetbrains.kotlin.multiplatform") apply false
    id("org.jetbrains.kotlin.jvm") apply false
    id("org.jetbrains.kotlin.android") apply false
    id("org.jetbrains.kotlin.plugin.serialization") apply false
    id("org.jetbrains.kotlin.plugin.compose") apply false
    id("com.android.application") apply false
    id("com.varabyte.kobweb.application") apply false
}

allprojects {
    group = "com.meowkotoba"
    version = "0.1.0-SNAPSHOT"
}

subprojects {
    repositories {
        google()
        mavenCentral()
    }
}

