package com.zara.e2e.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;

/**
 * Pausa demo controlable por -Ddemo.pausa=true/false.
 * Útil para presentaciones; en CI dejar en false.
 */
public class Wait implements Interaction {

    private static final String PROP_ENABLED = "demo.pausa";
    private static final String PROP_MS      = "demo.pausa.ms";
    private static final long DEFAULT_MS     = 500L;

    private final long millis;

    public Wait(long millis) {
        this.millis = millis;
    }

    public static Wait during(long millis) {
        return new Wait(millis);
    }

    public static Wait demoPause() {
        return new Wait(Long.parseLong(System.getProperty(PROP_MS, String.valueOf(DEFAULT_MS))));
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        boolean enabled = Boolean.parseBoolean(System.getProperty(PROP_ENABLED, "false"));
        if (!enabled) return;
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
