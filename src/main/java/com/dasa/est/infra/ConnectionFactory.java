package main.java.com.dasa.est.infra;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {
    // H2 em arquivo (persiste no diretório do projeto)
    private static final String URL = "jdbc:h2:./data/estoque;MODE=MySQL;DATABASE_TO_UPPER=false";
    private static final String USER = "sa";     // exigência: no código
    private static final String PASS = "sa";     // exigência: no código

    public static Connection get() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}