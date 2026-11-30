package com.zara.e2e.utils;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Test credentials resolved at runtime, never hardcoded in features or code.
 * Lookup order:
 *   1. JVM system property (-De2e.admin.email=...)
 *   2. Environment variable (E2E_ADMIN_EMAIL=...)
 *   3. The e2e-tests/.env file (ignored by git; see .env.example)
 */
public final class Credentials {

    private static final Path ENV_FILE = Path.of(System.getProperty("e2e.env.file", ".env"));
    private static final Map<String, String> DOT_ENV = loadDotEnv(ENV_FILE);

    private Credentials() { }

    public static String adminEmail() {
        return required("e2e.admin.email", "E2E_ADMIN_EMAIL");
    }

    public static String adminPassword() {
        return required("e2e.admin.password", "E2E_ADMIN_PASSWORD");
    }

    private static String required(String property, String key) {
        String value = System.getProperty(property);
        if (isBlank(value)) {
            value = System.getenv(key);
        }
        if (isBlank(value)) {
            value = DOT_ENV.get(key);
        }
        if (isBlank(value)) {
            throw new IllegalStateException("Missing test credential " + key + ": add it to "
                    + ENV_FILE.toAbsolutePath() + " (copy .env.example to .env)");
        }
        return value;
    }

    private static Map<String, String> loadDotEnv(Path file) {
        Map<String, String> values = new HashMap<>();
        if (!Files.isRegularFile(file)) {
            return values;
        }
        try {
            List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);
            for (String raw : lines) {
                String line = raw.trim();
                if (line.isEmpty() || line.startsWith("#") || !line.contains("=")) {
                    continue;
                }
                if (line.startsWith("export ")) {
                    line = line.substring("export ".length()).trim();
                }
                int eq = line.indexOf('=');
                String key = line.substring(0, eq).trim();
                String value = line.substring(eq + 1).trim();
                if (value.length() >= 2
                        && ((value.startsWith("\"") && value.endsWith("\""))
                        || (value.startsWith("'") && value.endsWith("'")))) {
                    value = value.substring(1, value.length() - 1);
                }
                values.put(key, value);
            }
        } catch (IOException e) {
            throw new IllegalStateException("Could not read " + file.toAbsolutePath(), e);
        }
        return values;
    }

    private static boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
