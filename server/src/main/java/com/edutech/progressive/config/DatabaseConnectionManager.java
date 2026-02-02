package com.edutech.progressive.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;

public class DatabaseConnectionManager {
    private static Properties properties = new Properties();
    @Autowired
    private static Environment env;

    private static void loadProperties(){
        String url = env.getProperty("spring.datasource.url");
        String username = env.getProperty("spring.datasource.username");
        String password = env.getProperty("spring.datasource.password");

        properties.put("url", url);
        properties.put("username", username);
        properties.put("password", password);
    }

        public static Connection getConnection() throws SQLException{
            String url = (String) properties.get("url");
            String username = (String) properties.get("username");
            String password = (String) properties.get("password");
            return DriverManager.getConnection(url, username, password);
        }
    }
