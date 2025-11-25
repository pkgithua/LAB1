plugins {
    kotlin("jvm") version "1.9.20"
    application
}

group = "com.tenantmanagement"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}

kotlin {
    jvmToolchain(17)
}

application {
    mainClass.set("com.tenantmanagement.TenantManagementLab1Kt")
}

