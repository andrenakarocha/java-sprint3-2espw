package main.java.com.dasa.est.infra;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseMigrator {
    public static void migrate() {
        try (Connection c = ConnectionFactory.get();
             Statement st = c.createStatement()) {

            st.execute("""
                CREATE TABLE IF NOT EXISTS products (
                  id IDENTITY PRIMARY KEY,
                  sku VARCHAR(64) NOT NULL UNIQUE,
                  name VARCHAR(255) NOT NULL,
                  price DECIMAL(15,2) NOT NULL,
                  quantity INT NOT NULL,
                  createdAt TIMESTAMP NOT NULL,
                  updatedAt TIMESTAMP NOT NULL
                )
            """);

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao migrar banco", e);
        }
    }
}