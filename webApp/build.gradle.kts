import com.varabyte.kobweb.gradle.application.util.configAsKobwebApplication

plugins {
    id("org.jetbrains.kotlin.multiplatform")
    id("org.jetbrains.kotlin.plugin.compose")
    id("org.jetbrains.kotlin.plugin.serialization")
    id("com.varabyte.kobweb.application")
}

kobweb {
    app {
        index {
            interceptUrls {
                enableSelfHosting()
            }
        }
    }
}

kotlin {
    configAsKobwebApplication(includeServer = false)

    sourceSets {
        jsMain.dependencies {
            implementation(project(":shared:core-model"))
            implementation(project(":shared:core-domain"))
            implementation(project(":shared:core-data"))
            implementation(project(":shared:core-sync"))
            implementation("org.jetbrains.compose.runtime:runtime:1.8.0")
            implementation("org.jetbrains.compose.html:html-core:1.8.0")
            implementation("com.varabyte.kobweb:kobweb-core:0.23.3")
            implementation("com.varabyte.kobweb:kobweb-silk:0.23.3")
        }
    }
}
