buildscript {
    repositories {
        mavenCentral()
    }
    dependencies {
        classpath("org.flywaydb:flyway-database-postgresql:${libs.versions.flyway.get()}")
    }
}

plugins {
    alias(libs.plugins.flyway)
    java
}

dependencies {
    runtimeOnly(libs.postgresql)
}

flyway {
    url = providers.environmentVariable("DB_URL")
        .orElse(providers.gradleProperty("dbUrl"))
        .get()
    user = providers.environmentVariable("DB_USER")
        .orElse(providers.gradleProperty("dbUser"))
        .get()
    password = providers.environmentVariable("DB_PASSWORD")
        .orElse(providers.gradleProperty("dbPassword"))
        .get()
    locations = arrayOf("filesystem:migrations")
}
