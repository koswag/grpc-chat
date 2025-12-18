plugins {
    kotlin("jvm")
    id("com.google.protobuf") version "0.9.4"
    id("org.jetbrains.compose")
    id("org.jetbrains.kotlin.plugin.compose")
}

group = "com.github.koswag"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
    maven("https://maven.pkg.jetbrains.space/public/p/compose/dev")
    google()
}

object Versions {
    const val KOTLINX_COROUTINES = "1.8.1"

    const val GRPC_KOTLIN_STUB = "1.4.1"
    const val GRPC = "1.64.0"
    const val PROTOBUF = "4.26.1"

    const val KOIN = "3.5.6"
    const val KOIN_COMPOSE = "1.1.5"
}

dependencies {
    protobuf(project(":protos"))

    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:${Versions.KOTLINX_COROUTINES}")

    implementation("com.google.protobuf:protobuf-kotlin:${Versions.PROTOBUF}")
    implementation("io.grpc:grpc-kotlin-stub:${Versions.GRPC_KOTLIN_STUB}")
    implementation("io.grpc:grpc-protobuf:${Versions.GRPC}")
    implementation("io.grpc:grpc-netty:${Versions.GRPC}")

    implementation(compose.desktop.currentOs)

    implementation(platform("io.insert-koin:koin-bom:${Versions.KOIN}"))
    implementation("io.insert-koin:koin-core:${Versions.KOIN}")
    implementation("io.insert-koin:koin-compose:${Versions.KOIN_COMPOSE}")

    testImplementation(kotlin("test"))
}

protobuf {
    protoc {
        artifact = "com.google.protobuf:protoc:${Versions.PROTOBUF}"
    }

    plugins {
        create("grpc") {
            artifact = "io.grpc:protoc-gen-grpc-java:${Versions.GRPC}"
        }
        create("grpckt") {
            artifact = "io.grpc:protoc-gen-grpc-kotlin:${Versions.GRPC_KOTLIN_STUB}:jdk8@jar"
        }
    }

    generateProtoTasks {
        all().forEach {
            it.plugins {
                create("grpc")
                create("grpckt")
            }
            it.builtins {
                create("kotlin")
            }
        }
    }
}

tasks.test {
    useJUnitPlatform()
}

kotlin {
    jvmToolchain(17)
}