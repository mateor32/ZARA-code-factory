package com.zara.e2e.interactions;

import com.zara.e2e.utils.Constants;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.time.Duration;

/**
 * Espera a que un mensaje de la UI sea visible.
 */
public class WaitForMessage implements Interaction {

    private final Target target;
    private final int timeoutSeconds;

    public WaitForMessage(Target target, int timeoutSeconds) {
        this.target = target;
        this.timeoutSeconds = timeoutSeconds;
    }

    public static WaitForMessage toAppear(Target target) {
        return Tasks.instrumented(WaitForMessage.class, target, Constants.DEFAULT_WAIT_SECONDS);
    }

    public static WaitForMessage toAppear(Target target, int seconds) {
        return Tasks.instrumented(WaitForMessage.class, target, seconds);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(target, WebElementStateMatchers.isVisible())
                        .forNoMoreThan(Duration.ofSeconds(timeoutSeconds))
        );
    }
}
