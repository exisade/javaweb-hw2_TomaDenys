package com.example.db;

import com.example.db.util.SqlScriptExecutor;

import java.sql.Connection;
import java.sql.SQLException;

public class DatabasePopulateService {

    private static final String POPULATE_SCRIPT_PATH = "sql/populate_db.sql";

    public static void main(String[] args) {
        Connection connection = Database.getInstance().getConnection();
        try {
            SqlScriptExecutor.execute(connection, POPULATE_SCRIPT_PATH);
            System.out.println("Database populated successfully.");
        } catch (SQLException e) {
            throw new IllegalStateException("Failed to populate database", e);
        }
    }
}
