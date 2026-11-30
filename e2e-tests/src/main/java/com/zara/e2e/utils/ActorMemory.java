package com.zara.e2e.utils;

/**
 * Claves usadas con {@code actor.remember(key, value)} / {@code actor.recall(key)}
 * para compartir datos entre pasos.
 */
public final class ActorMemory {

    private ActorMemory() { }

    public static final String EMAIL         = "email";
    public static final String PASSWORD      = "password";
    public static final String NAME          = "name";
    public static final String TOKEN         = "token";
    public static final String LAST_ROLE     = "lastRoleName";
    public static final String LAST_ROLE_DESCRIPTION = "lastRoleDescription";
    public static final String LAST_CATEGORY = "lastCategoryName";
    public static final String LAST_TEMPLATE = "lastTemplateName";
    public static final String LAST_USER     = "lastUserName";
}
