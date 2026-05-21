plugins {
    id("com.android.application")
}

android {
    defaultConfig {
        applicationId = "com.rs.vpn.plugin.shadowquic"
    }
    namespace = "com.rs.vpn.plugin.shadowquic"
}

setupPlugin("shadowquic")