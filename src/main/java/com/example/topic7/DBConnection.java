package com.example.topic7;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection connect() {
        try {
            String url = EnvConfig.get("DB_URL");
            String user = EnvConfig.get("DB_USER");
            String password = EnvConfig.get("DB_PASSWORD");

            return DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}