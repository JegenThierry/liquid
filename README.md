# Liquid

Manage your liquidity with liquid.thierry.beer

## Database

To start the database, run one of the following two commands (ensure the `.env` file has been created first):

```bash
docker compose up -d
docker compose up liquid-db -d
```

Provide the required DB information for jOOQ codegen and Flyway to operate in `gradle.properties`.

You can run:
- `./gradlew :liquid-db:flywayMigrate` to apply the migrations in `liquid-db/migrations`.
- `./gradlew :liquid-jooq:jooqCodegen` to generate the jOOQ Kotlin sources from that schema (it runs `flywayMigrate` first).
