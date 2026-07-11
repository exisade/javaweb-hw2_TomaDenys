package com.example.db;

import com.example.db.util.SqlScriptExecutor;

import java.sql.Connection;
import java.sql.SQLException;

public class DatabaseInitService {

    private static final String INIT_SCRIPT_PATH = "sql/init_db.sql";

    public static void main(String[] args) {
        Connection connection = Database.getInstance().getConnection();
        try {
            SqlScriptExecutor.execute(connection, INIT_SCRIPT_PATH);
            System.out.println("Database schema created successfully.");
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to initialize database schema", e);
        }
    }
}
