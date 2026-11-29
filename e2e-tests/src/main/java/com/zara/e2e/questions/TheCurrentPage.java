package com.zara.e2e.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

/**
 * Pregunta sobre la página/sección actual.
 */
public class TheCurrentPage {

    private TheCurrentPage() { }

    public static Question<String> url() {
        return actor -> BrowseTheWeb.as(actor).getDriver().getCurrentUrl();
    }

    public static Question<String> title() {
        return actor -> BrowseTheWeb.as(actor).getDriver().getTitle();
    }

    public static Question<Boolean> urlContains(String fragment) {
        return actor -> {
            String current = BrowseTheWeb.as(actor).getDriver().getCurrentUrl();
            return current != null && current.contains(fragment);
        };
    }
}
