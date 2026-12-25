plugins {
    id("net.labymod.labygradle")
    id("net.labymod.labygradle.addon")
}

val versions = providers.gradleProperty("net.labymod.minecraft-versions").get().split(";")

group = "net.azuredawn"
version = providers.environmentVariable("VERSION").getOrElse("0.1.0")

labyMod {
    defaultPackageName = "net.azuredawn.patpat"

    minecraft {
        // LabyGradle requires the version registration configuration block.
        registerVersion(versions.toTypedArray()) {
            runs {
                getByName("client") {
                    // Keep the template's default client run configuration.
                }
            }
        }
    }

    addonInfo {
        namespace = "patpat"
        displayName = "PatPat"
        author = "gvvv"
        description = "Pet and pat living entities in Minecraft."
        minecraftVersion = "*"
        version = rootProject.version.toString()
    }
}

subprojects {
    plugins.apply("net.labymod.labygradle")
    plugins.apply("net.labymod.labygradle.addon")

    group = rootProject.group
    version = rootProject.version

    extensions.findByType(JavaPluginExtension::class.java)?.apply {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
}
