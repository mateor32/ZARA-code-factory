package com.zara.e2e.utils;

/**
 * Constantes globales del proyecto de pruebas E2E.
 */
public final class Constants {

    private Constants() { }

    /** URL base del frontend bajo prueba (archivos HTML servidos localmente). */
    public static final String BASE_URL =
            System.getProperty("app.base.url", "http://localhost:8080");

    /** URL base de la API consumida por el frontend. */
    public static final String API_BASE_URL =
            System.getProperty("api.base.url", "https://supplychain-api-dzmc.onrender.com");

    // Rutas del frontend
    public static final String PATH_LOGIN       = "/index.html";
    public static final String PATH_REGISTER    = "/pages/register.html";
    public static final String PATH_DASHBOARD   = "/pages/dashboard.html";
    public static final String PATH_USERS       = "/pages/users.html";
    public static final String PATH_ROLES       = "/pages/roles.html";
    public static final String PATH_CATEGORIES  = "/pages/categories.html";
    public static final String PATH_TEMPLATES   = "/pages/templates.html";
    public static final String PATH_SALES       = "/pages/sales.html";

    // Timeouts (en segundos)
    public static final int DEFAULT_WAIT_SECONDS = 10;
    public static final int SHORT_WAIT_SECONDS   = 3;
    public static final int LONG_WAIT_SECONDS    = 20;

    // Credenciales por defecto (para entornos demo)
    public static final String DEFAULT_ADMIN_EMAIL    = "admin@zara.com";
    public static final String DEFAULT_ADMIN_PASSWORD = "Admin123*";
}
