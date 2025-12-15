package org.summer.config;

public class EnvConfig {

    public static final String DYNAMODB_TABLE =
            get("DYNAMODB_TABLE_NAME");

    public static final String CLIENT_ID =
            get("CLIENT_ID");

    private static String get(String key) {
        String value = System.getenv(key);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Env var not defined: " + key);
        }
        return value;
    }
}
