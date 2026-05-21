plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
include(":library:proto")
include(":library:proto-stub")

include(":plugin:api")
include(":plugin:shadowquic")
include(":plugin:naive")

include(":app")

rootProject.name = "Fast Vpn"
