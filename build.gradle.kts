plugins {
    kotlin("jvm") version "2.3.0"
    application
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
    maven { url = uri("https://jitpack.io") }
}

dependencies {
    testImplementation(kotlin("test"))
    implementation("com.github.jkcclemens:khttp:0.1.0")
    implementation("org.jsoup:jsoup:1.15.3")
    implementation("org.json:json:20240303")
    implementation("org.jsoup:jsoup:1.17.2")
    implementation("org.yaml:snakeyaml:2.2")
}

application {
    mainClass.set("MainKt")
    applicationDefaultJvmArgs = listOf(
        "--add-opens", "java.base/java.net=ALL-UNNAMED",
        "--add-opens", "java.base/sun.net.www.protocol.https=ALL-UNNAMED",
        "--add-opens", "java.base/sun.net.www.protocol.http=ALL-UNNAMED",
        "--add-opens", "java.base/sun.net.www=ALL-UNNAMED"
    )
}

kotlin {
    jvmToolchain(22)
}

tasks.test {
    useJUnitPlatform()
}