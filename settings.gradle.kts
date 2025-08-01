rootProject.name = "ticket-system"

dependencyResolutionManagement {
    repositories {
        mavenCentral()
        maven("https://packages.confluent.io/maven/")
    }
}

include("api-gateway")
include("ticket-service")
include("seat-service")
include("user-service")
include("shared")