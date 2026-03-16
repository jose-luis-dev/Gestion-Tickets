package com.ticketSystem.config;

import com.ticketSystem.exception.DatabaseException;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(
                    DatabaseConfig.getUrl(),
                    DatabaseConfig.getUser(),
                    DatabaseConfig.getPassword()
            );
        } catch (Exception e){
            throw new DatabaseException("Error connecting to database", e);
        }
    }
}
