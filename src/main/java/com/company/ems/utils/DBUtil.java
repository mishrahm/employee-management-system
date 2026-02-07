package com.company.ems.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
    private static final String URL = "jdbc:mysql://localhost:3306/employee_db_dao";

    private static final String USERNAME = "root";

    private static final String PASSWORD = "Rootuser@121!";
    
    // 🔑 Always returns a NEW connection
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
   
}