package br.com.fiap.supply.infra.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {
    private static final boolean USE_SQLITE = true;

    private static final String URL_SQLITE = "jdbc:sqlite:supply.db";
    private static final String USER_SQLITE = "admin";
    private static final String PASS_SQLITE = "admin123";

    // Oracle (exemplo)
    // private static final String URL_ORACLE = "jdbc:oracle:thin:@//localhost:1521/XEPDB1";
    // private static final String USER_ORACLE = "FIAP_USER";
    // private static final String PASS_ORACLE = "FIAP_PASS";

    public static Connection get() {
        try {
            if (USE_SQLITE) return DriverManager.getConnection(URL_SQLITE, USER_SQLITE, PASS_SQLITE);
            // else return DriverManager.getConnection(URL_ORACLE, USER_ORACLE, PASS_ORACLE);
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao obter conexão", e);
        }
        throw new IllegalStateException("Configuração inválida");
    }
}
