package com.prashanth.framework.config;

public final class TestConfig {
    private TestConfig() {}

    public static String baseUrl() {
        return System.getProperty("baseUrl", "https://example.com");
    }

    public static String apiBaseUrl() {
        return System.getProperty("apiBaseUrl", "https://jsonplaceholder.typicode.com");
    }

    public static boolean headless() {
        return Boolean.parseBoolean(System.getProperty("headless", "true"));
    }
}
