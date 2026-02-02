package com.automation.config;

import java.io.InputStream;
import java.util.Properties;

public class TestConfig {
    private static final Properties PROPS = new Properties();

    static {
        try (InputStream is = TestConfig.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (is != null) PROPS.load(is);
        } catch (Exception e) {
            throw new RuntimeException("Cannot load config.properties", e);
        }
    }

    public static String get(String key) {
        String sys = System.getProperty(key);
        if (sys != null && !sys.trim().isEmpty()) return sys;
        return PROPS.getProperty(key);
    }

    public static String get(String key, String defaultValue) {
        String val = get(key);
        return (val == null || val.trim().isEmpty()) ? defaultValue : val;
    }

    public static boolean getBoolean(String key, boolean defaultValue) {
        String val = get(key);
        return (val == null) ? defaultValue : Boolean.parseBoolean(val);
    }
}
