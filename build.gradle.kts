plugins {
    id("java-library")
    id("com.gradleup.shadow") version "9.6.1"
    id("xyz.jpenilla.run-paper") version "3.1.0"
}

repositories {
    mavenCentral()
    exclusiveContent {
        forRepository { maven("https://maven.canvasmc.io/public/") }
        filter { includeModule("io.canvasmc.canvas", "canvas-api") }
    }
    maven("https://repo.papermc.io/repository/maven-public/")
    maven("https://repo.fancyinnovations.com/releases")
}

// Both APIs provide the Bukkit capability. Resolve Canvas separately and append it after Paper.
val canvasApi = configurations.create("canvasApi") {
    isCanBeConsumed = false
    isTransitive = false
}

dependencies {
    compileOnly("io.papermc.paper:paper-api:1.21.4-R0.1-SNAPSHOT")
    canvasApi("io.canvasmc.canvas:canvas-api:1.21.11-R0.1-SNAPSHOT")

    for (module in listOf("platform-paper", "core", "leafpile", "locatables")) {
        compileOnly("games.cubi.raycastedantiesp:$module") { isTransitive = false }
    }
    compileOnly("com.jtprince.coordinateoffset:coordinateoffset-api:6.1.7")

    compileOnly("de.oliver:FancyHolograms:2.9.1")
    compileOnly("de.oliver:FancyNpcs:2.9.2")
}

sourceSets.main {
    compileClasspath += canvasApi
}

java {
    toolchain.languageVersion = JavaLanguageVersion.of(21)
}

tasks {
    build {
        dependsOn(shadowJar)
    }

    runServer {
        // Configure the Minecraft version for our task.
        // This is the only required configuration besides applying the plugin.
        // Your plugin's jar (or shadowJar if present) will be used automatically.
        minecraftVersion("1.21.4")
        jvmArgs("-Xms2G", "-Xmx2G", "-Dcom.mojang.eula.agree=true")
    }

    processResources {
        val props = mapOf("version" to version, "description" to project.description.orEmpty())
        filesMatching("paper-plugin.yml") {
            expand(props)
        }
    }
}

abstract class UpdateRaycastedAntiESP : DefaultTask() {
    @get:Inject
    abstract val execOps: ExecOperations

    @TaskAction
    fun update() {
        execOps.exec {
            commandLine("git", "submodule", "update", "--init", "--remote", "--checkout", "--", "RaycastedAntiESP")
        }
        // Only the outer submodule follows main. Its dependencies must match the selected commit.
        execOps.exec {
            commandLine("git", "-C", "RaycastedAntiESP", "submodule", "update", "--init", "--recursive")
        }
    }
}

tasks.register<UpdateRaycastedAntiESP>("updateRaycastedAntiESP") {
    group = "bridge"
    description = "Update Bridge's RaycastedAntiESP submodule to origin/main and initialize its pinned dependencies."
}
