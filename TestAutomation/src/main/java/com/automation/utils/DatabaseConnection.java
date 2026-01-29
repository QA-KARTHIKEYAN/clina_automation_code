package com.automation.utils;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {
	
	
    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/testdb",
            "user",
            "password"
        );
    }
	
	
	
}