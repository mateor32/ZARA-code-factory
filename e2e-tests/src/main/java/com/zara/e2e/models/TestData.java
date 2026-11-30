package com.zara.e2e.models;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.UUID;

/**
 * Generador de datos únicos para pruebas (timestamp + contador atómico).
 */
public final class TestData {

    private static final AtomicInteger COUNTER = new AtomicInteger(1);

    private TestData() { }

    private static String suffix() {
        return UUID.randomUUID() + "-" + COUNTER.getAndIncrement();
    }

    public static String uniqueEmail() {
        return "user" + suffix() + "@zara-test.com";
    }

    public static String uniqueName(String base) {
        return base + " " + suffix();
    }

    public static String uniqueRoleName() {
        return "Rol " + suffix();
    }

    public static String uniqueCategoryName() {
        return "Categoria " + suffix();
    }

    public static String uniqueTemplateName() {
        return "Template " + suffix();
    }

    public static String uniquePassword() {
        return "Pwd" + suffix() + "!";
    }
}
