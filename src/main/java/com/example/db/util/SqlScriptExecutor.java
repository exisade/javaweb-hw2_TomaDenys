package com.example.db.util;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public final class SqlScriptExecutor {

    private SqlScriptExecutor() {
    }

    public static void execute(Connection connection, String scriptPath) throws SQLException {
        String script = SqlFileReader.read(scriptPath);
        try (Statement statement = connection.createStatement()) {
            for (String sqlStatement : splitStatements(script)) {
                statement.execute(sqlStatement);
            }
        }
    }

    private static List<String> splitStatements(String script) {
        List<String> statements = new ArrayList<>();
        for (String rawStatement : script.split(";")) {
            String statement = stripComments(rawStatement).trim();
            if (!statement.isEmpty()) {
                statements.add(statement);
            }
        }
        return statements;
    }

    private static String stripComments(String sql) {
        StringBuilder result = new StringBuilder();
        for (String line : sql.split("\n")) {
            String trimmedLine = line.trim();
            if (!trimmedLine.startsWith("--")) {
                result.append(line).append('\n');
            }
        }
        return result.toString();
    }
}
