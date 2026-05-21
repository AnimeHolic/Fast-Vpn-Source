plugins {
    id("com.android.application")
}

android {
    defaultConfig {
        applicationId = "com.rs.vpn.plugin.naive"
    }
    namespace = "com.rs.vpn.plugin.naive"
}

setupPlugin("naive")