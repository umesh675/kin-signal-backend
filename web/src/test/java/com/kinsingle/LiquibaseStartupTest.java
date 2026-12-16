package com.kinsingle;

import javax.sql.DataSource;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE, properties = {
        "spring.datasource.url=jdbc:h2:mem:liquibase-startup-test",
        "spring.datasource.username=sa",
        "spring.datasource.password="
})
class LiquibaseStartupTest {

    @Autowired
    private DataSource dataSource;

    @Test
    void loadsMasterChangelogOnStartup() throws Exception {
        try (var connection = dataSource.getConnection();
             var statement = connection.createStatement();
             var rows = statement.executeQuery("SELECT LOCKED FROM DATABASECHANGELOGLOCK WHERE ID = 1")) {
            assertThat(rows.next()).isTrue();
            assertThat(rows.getBoolean("LOCKED")).isFalse();
        }
    }
}
