plugins {
    id("dev.architectury.loom")
    id("architectury-plugin")
    id("maven-publish")
}

group = rootProject.group
version = rootProject.version
base.archivesName.set("owo-dark-ui-neoforge")
architectury {
    platformSetupLoomIde()
    neoForge()
}
loom { silentMojangMappingsLicense() }
repositories {
    maven("https://maven.neoforged.net/releases/")
    maven("https://maven.wispforest.io/releases/")
    maven("https://maven.su5ed.dev/releases/")
    mavenCentral()
}
sourceSets.main {
    java.srcDir(rootProject.file("src/main/java"))
    java.srcDir(rootProject.file("src/client/java"))
    resources.srcDir(rootProject.file("src/main/resources"))
    resources.exclude("fabric.mod.json")
}
sourceSets.test { java.srcDir(rootProject.file("src/test/java")) }
dependencies {
    minecraft("com.mojang:minecraft:${property("minecraft_version")}")
    mappings(loom.officialMojangMappings())
    neoForge("net.neoforged:neoforge:${property("neoforge_version")}")
    modImplementation("io.wispforest:owo-lib-neoforge:${property("owo_neoforge_version")}")
    testImplementation("org.assertj:assertj-core:${property("assertj_version")}")
    testImplementation("org.junit.jupiter:junit-jupiter:${property("junit_version")}")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}
java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(21))
    withSourcesJar()
}
tasks.test { useJUnitPlatform() }
tasks.processResources {
    inputs.property("version", project.version)
    filesMatching("META-INF/neoforge.mods.toml") { expand("version" to project.version) }
}
tasks.jar {
    from(rootProject.file("LICENSE")) { rename { "LICENSE_owo-dark-ui" } }
}
publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            artifactId = base.archivesName.get()
            from(components["java"])
        }
    }
    repositories {
        maven {
            name = "PagesMaven"
            url = rootProject.uri(findProperty("pagesMavenDir") ?: rootProject.layout.buildDirectory.dir("pages-maven"))
        }
        maven {
            name = "LocalMaven"
            url = rootProject.layout.buildDirectory.dir("maven-repository").get().asFile.toURI()
        }
    }
}
