plugins {
    alias(libs.plugins.kotlin.spring)
    alias(libs.plugins.jooq.codegen)
    alias(libs.plugins.spring.dependency.management)
}

val migrations = project(":liquid-db").layout.projectDirectory.dir("migrations")

dependencies {
    implementation(project(":liquid-api"))

    implementation(libs.spring.boot.starter.jooq)

    jooqCodegen(libs.postgresql)

    testImplementation(libs.spring.boot.starter.test)
    testImplementation(libs.kotlin.test.junit5)
    testRuntimeOnly(libs.junit.platform.launcher)
}

jooq {
    configuration {
        jdbc {
            driver = "org.postgresql.Driver"
            url = providers.environmentVariable("DB_URL")
                .orElse(providers.gradleProperty("dbUrl"))
                .get()
            user = providers.environmentVariable("DB_USER")
                .orElse(providers.gradleProperty("dbUser"))
                .get()
            password = providers.environmentVariable("DB_PASSWORD")
                .orElse(providers.gradleProperty("dbPassword"))
                .get()
        }

        generator {
            name = "org.jooq.codegen.KotlinGenerator"
            database {
                name = "org.jooq.meta.postgres.PostgresDatabase"
                inputSchema = "public"
                excludes = "flyway_schema_history"
            }
            generate {
                isJavaTimeTypes = true
                isGlobalObjectReferences = true
            }
            target {
                packageName = "thierry.beer.liquid.jooq.generated"
                directory = "src/main/kotlin"
                isClean = true
            }
        }
    }
}

tasks.named("jooqCodegen") {
    dependsOn(":liquid-db:flywayMigrate")
    inputs.dir(migrations)
}
