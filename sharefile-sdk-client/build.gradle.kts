val jacksonVersion = providers.gradleProperty("jacksonVersion").get()
val slf4jVersion = providers.gradleProperty("slf4jVersion").get()

dependencies {
    api(project(":sharefile-sdk-core"))
    api("com.fasterxml.jackson.core:jackson-databind:$jacksonVersion")
    implementation("org.slf4j:slf4j-api:$slf4jVersion")

    testImplementation(platform("org.junit:junit-bom:5.11.3"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testImplementation("org.assertj:assertj-core:3.26.3")
    testRuntimeOnly("ch.qos.logback:logback-classic:1.5.12")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}
