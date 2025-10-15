plugins {
    id("java")
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    // BOM de JUnit 5 — alinea todas las dependencias de JUnit automáticamente
    testImplementation(platform("org.junit:junit-bom:5.10.0"))

    // Módulos principales de JUnit 5
    testImplementation("org.junit.jupiter:junit-jupiter")
}

tasks.test {
    // Usa el motor de JUnit 5
    useJUnitPlatform()
}
