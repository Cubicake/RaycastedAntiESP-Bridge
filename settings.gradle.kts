import java.util.Properties

rootProject.name = "RaycastedAntiESP-Bridge"

// Allow the update task to bootstrap an empty submodule before Gradle configures the included build.
if (gradle.startParameter.taskNames.singleOrNull()?.substringAfterLast(':') != "updateRaycastedAntiESP") {
    val local = Properties()
    val localFile = file("local.properties")
    if (localFile.isFile) localFile.inputStream().use { local.load(it) }
    val antiEspDir = providers.gradleProperty("raycastedAntiEspDir")
        .getOrElse(local.getProperty("raycastedAntiEspDir", "RaycastedAntiESP"))

    includeBuild(antiEspDir) {
        dependencySubstitution {
            for (module in listOf("platform-paper", "core", "leafpile", "locatables")) {
                substitute(module("games.cubi.raycastedantiesp:$module")).using(project(":$module"))
            }
        }
    }
}
