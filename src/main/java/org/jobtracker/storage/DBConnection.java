package org.jobtracker.storage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static DBConnection instance;
    private final Connection connection;

    private static final String URL = "jdbc:postgresql://localhost:5432/job_tracker";
    private static final String USER = "postgres";
    private static final String PASSWORD = "open";

    private DBConnection () {
        try {
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("connected db successfully");
        } catch (SQLException e) {
            throw new RuntimeException("Database connection failed : " + e.getMessage());
        }
    }

    public static DBConnection getInstance() {
        if(instance == null) {
            instance = new DBConnection();
        }
        return instance;
    }

    public Connection getConnection() {
        return connection;
    }
}

