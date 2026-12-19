rootProject.name = "owo-dark-ui"

pluginManagement {
	repositories {
		maven("https://maven.fabricmc.net/")
		maven("https://maven.architectury.dev/")
		maven("https://maven.minecraftforge.net/")
		mavenCentral()
		gradlePluginPortal()
	}
}
include("neoforge")
