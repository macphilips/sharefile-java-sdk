plugins {
    `java-platform`
    `maven-publish`
}

val jreleaserStagingRepository = rootProject.layout.buildDirectory.dir("staging-deploy")

group = rootProject.group
version = rootProject.version

val jacksonVersion = providers.gradleProperty("jacksonVersion").get()
val slf4jVersion = providers.gradleProperty("slf4jVersion").get()

dependencies {
    constraints {
        api(project(":sharefile-sdk-core"))
        api(project(":sharefile-sdk-client"))
        api(project(":sharefile-spring-boot-starter"))
        api("com.fasterxml.jackson.core:jackson-databind:$jacksonVersion")
        api("com.fasterxml.jackson.datatype:jackson-datatype-jsr310:$jacksonVersion")
        api("org.slf4j:slf4j-api:$slf4jVersion")
    }
}

publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            from(components["javaPlatform"])
            pom {
                name.set(project.name)
                description.set("ShareFile REST API SDK for Java - BOM")
                url.set("https://github.com/macphilips/sharefile-java-sdk")
                licenses {
                    license {
                        name.set("MIT License")
                        url.set("https://opensource.org/licenses/MIT")
                    }
                }
                developers {
                    developer {
                        id.set("macphilips")
                        name.set("Titilope Morolari")
                    }
                }
                scm {
                    url.set("https://github.com/macphilips/sharefile-java-sdk")
                    connection.set("scm:git:git://github.com/macphilips/sharefile-java-sdk.git")
                    developerConnection.set("scm:git:ssh://github.com/macphilips/sharefile-java-sdk.git")
                }
            }
        }
    }
    repositories {
        maven {
            name = "GitHubPackages"
            url = uri("https://maven.pkg.github.com/macphilips/sharefile-java-sdk")
            credentials {
                username =
                    providers.environmentVariable("GITHUB_ACTOR").orElse(
                        providers.environmentVariable("GITHUB_PACKAGES_USERNAME")
                    ).orNull
                password =
                    providers.environmentVariable("GITHUB_TOKEN").orElse(
                        providers.environmentVariable("GITHUB_PACKAGES_TOKEN")
                    ).orNull
            }
        }
        maven {
            name = "JReleaserStaging"
            url = uri(jreleaserStagingRepository)
        }
        maven {
            name = "CentralSnapshots"
            url = uri("https://central.sonatype.com/repository/maven-snapshots/")
            credentials {
                username = providers.environmentVariable("CENTRAL_PORTAL_USERNAME").orNull
                password = providers.environmentVariable("CENTRAL_PORTAL_PASSWORD").orNull
            }
        }
    }
}
