package com.example.jdbc;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class DBConfig {
    public static Properties load() {
        Properties props = new Properties();
        try (InputStream is = DBConfig.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (is == null) throw new RuntimeException("config.properties not found in src/main/resources");
            props.load(is);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
        return props;
    }
}
