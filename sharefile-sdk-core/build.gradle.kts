val jacksonVersion = providers.gradleProperty("jacksonVersion").get()
val slf4jVersion = providers.gradleProperty("slf4jVersion").get()

dependencies {
    implementation("com.fasterxml.jackson.core:jackson-databind:$jacksonVersion")
    implementation("com.fasterxml.jackson.datatype:jackson-datatype-jsr310:$jacksonVersion")
    implementation("org.slf4j:slf4j-api:$slf4jVersion")

    testImplementation(platform("org.junit:junit-bom:5.11.3"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testImplementation("org.assertj:assertj-core:3.27.7")
    testRuntimeOnly("ch.qos.logback:logback-classic:1.5.13")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}
