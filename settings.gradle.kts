pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }

    plugins {
        id("org.jetbrains.kotlin.multiplatform") version "2.2.20"
        id("org.jetbrains.kotlin.jvm") version "2.2.20"
        id("org.jetbrains.kotlin.android") version "2.2.20"
        id("org.jetbrains.kotlin.plugin.serialization") version "2.2.20"
        id("org.jetbrains.kotlin.plugin.compose") version "2.2.20"
        id("com.android.application") version "8.7.3"
        id("com.varabyte.kobweb.application") version "0.23.3"
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.PREFER_PROJECT)

    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "meowkotoba"

include(":shared:core-model")
include(":shared:core-domain")
include(":shared:core-data")
include(":shared:core-sync")
include(":webApp")
include(":server")

// Android requires a local SDK. Enable it explicitly after installing one:
// gradle -PincludeAndroid :androidApp:assembleDebug
if (providers.gradleProperty("includeAndroid").isPresent) {
    include(":androidApp")
}
