package com.zara.e2e.interactions;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.WebElement;

/**
 * Clears a field and types a sensitive value (e.g. a password) without
 * exposing it in the Serenity report or the logs.
 */
public class TypeSecret implements Interaction {

    private final String value;
    private final Target target;

    public TypeSecret(String value, Target target) {
        this.value = value == null ? "" : value;
        this.target = target;
    }

    public static TypeSecret into(Target target, String value) {
        return Tasks.instrumented(TypeSecret.class, value, target);
    }

    @Override
    @Step("{0} enters a hidden value into #target")
    public <T extends Actor> void performAs(T actor) {
        WebElement field = target.resolveFor(actor);
        field.clear();
        field.sendKeys(value);
        actor.attemptsTo(Wait.demoPause());
    }

    @Override
    public String toString() {
        return "TypeSecret into " + target;
    }
}
