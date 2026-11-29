package com.zara.e2e.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Clear;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.targets.Target;

/**
 * Limpia un campo y escribe el texto indicado.
 */
public class ClearAndType implements Interaction {

    private final String value;
    private final Target target;

    public ClearAndType(String value, Target target) {
        this.value = value == null ? "" : value;
        this.target = target;
    }

    public static ClearAndType the(String value, Target target) {
        return Tasks.instrumented(ClearAndType.class, value, target);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Clear.field(target),
                Enter.theValue(value).into(target),
                Wait.demoPause()
        );
    }
}
