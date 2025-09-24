package br.com.fiap.supply.infra.db;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.nio.file.*;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class DbBootstrap {
    public static void ensure() {
        try (Connection c = ConnectionFactory.get(); Statement st = c.createStatement()) {
            try {
                st.executeQuery("SELECT 1 FROM item LIMIT 1");
                return;
            } catch (SQLException e) {
                String sql = Files.readString(Path.of("sql/schema-sqlite.sql"), StandardCharsets.UTF_8);
                for (String s : sql.split(";\n")) {
                    String stmt = s.trim();
                    if (!stmt.isEmpty()) st.execute(stmt);
                }
            }
        } catch (SQLException | IOException e) {
            throw new RuntimeException("Falha bootstrap DB", e);
        }
    }
}
