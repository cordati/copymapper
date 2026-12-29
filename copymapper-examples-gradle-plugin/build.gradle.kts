plugins {
    java
    id("com.cordati.copymapper.copybook")
}

repositories {
    mavenCentral()
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

dependencies {
    implementation("com.cordati.copymapper:copymapper-core")
    annotationProcessor("com.cordati.copymapper:copymapper-processor")

    testImplementation("com.cordati.copymapper:copymapper-transport-simulator")
    testImplementation(platform("org.junit:junit-bom:6.1.3"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testImplementation("org.assertj:assertj-core:3.27.7")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

// Generate the classes of each copybook in src/main/copybook. The directory of a copybook
// gives its subpackage: orders/ORDER.cpy goes to com.cordati.copymapper.examples.plugin.orders.
copymapper {
    copybooks {
        packageName = "com.cordati.copymapper.examples.plugin"
        copyDirs.from("src/main/copylib")
    }
}

tasks.test {
    useJUnitPlatform()
}
