package com.example.config;

import com.google.gson.Gson;
import java.io.FileReader;
import java.util.Map;

public class ConfigReader {
    private static Map<String, Object> config;

    static {
        try (FileReader reader = new FileReader("src/test/resources/config.json")) {
            config = new Gson().fromJson(reader, Map.class);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load config.json", e);
        }
    }

    public static String get(String key) {
        Object v = config.get(key);
        return v == null ? null : v.toString();
    }
}
