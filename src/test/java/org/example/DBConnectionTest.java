package org.example;

import org.example.config.DatabaseConfig;
import org.junit.jupiter.api.Test;

import javax.sql.DataSource;
import java.sql.Connection;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class DBConnectionTest {

    @Test
    public void testConnection() throws Exception {
        String url = "jdbc:postgresql://localhost:5432/training_db";
        String username = "postgres";
        String password = "0010";

        DataSource dataSource = DatabaseConfig.createDataSource(url, username, password);
        Connection connection = dataSource.getConnection();

        assertNotNull(connection);
        System.out.println("DB connected successfully");

        connection.close();
    }
}
