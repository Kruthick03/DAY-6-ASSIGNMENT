package com.day6minibugtracker.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/bugtracker?useSSL=false&allowPublicKeyRetrieval=true";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "Kruthickm5364";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }

    public static void closePool1() {

        throw new UnsupportedOperationException("Unimplemented method 'closePool'");
    }

    public static void closePool() {
  
        throw new UnsupportedOperationException("Unimplemented method 'closePool'");
    }
}
