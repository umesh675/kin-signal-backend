# kin-signal-backend

## Database migrations

Liquibase loads `liquabase/src/main/resources/db/changelog/changelog-master.yml`
when the `web` application starts. Add change sets or include migration files
from the master changelog in the order they should run.

The application and the Liquibase Maven plugin use MySQL Connector/J. Set
`DATASOURCE_URL` to your MySQL JDBC URL (for example,
`jdbc:mysql://localhost:3306/kinsingle`) and set `DATASOURCE_USERNAME`
in your environment.

### Run migrations separately

Set the datasource environment variables above and run this from the project
root to apply pending changesets without starting the application.

```powershell
mvn -pl liquabase liquibase:update
```

In IntelliJ IDEA, set these variables on the **Maven** run configuration that
executes the goal. Spring Boot run configurations pass their variables to the
application process.

Use `mvn -pl liquabase liquibase:updateSQL` to generate a SQL preview.

Set `SPRING_LIQUIBASE_ENABLED=false` when starting `web` if you want migrations
to run only through Maven.
