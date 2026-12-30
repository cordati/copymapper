plugins {
    application
    id("org.graalvm.buildtools.native") version "1.1.18"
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
    implementation("com.cordati.copymapper:copymapper-transport-simulator")
    annotationProcessor("com.cordati.copymapper:copymapper-processor")
}

application {
    mainClass = "com.cordati.copymapper.nativetest.NativeSmokeTest"
}

graalvmNative {
    // Use only the configuration that the CopyMapper JARs contain. This proves that the
    // generated code and copymapper-core need no extra reachability metadata.
    metadataRepository {
        enabled = false
    }
    binaries {
        named("main") {
            imageName = "copymapper-native-test"
        }
    }
}
