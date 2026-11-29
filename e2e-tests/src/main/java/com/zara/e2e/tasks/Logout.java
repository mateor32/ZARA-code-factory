package com.zara.e2e.tasks;

import com.zara.e2e.interactions.Wait;
import com.zara.e2e.userinterfaces.DashboardPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

/**
 * Cierra la sesión del usuario.
 */
public class Logout implements Task {

    public static Logout now() {
        return Tasks.instrumented(Logout.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(DashboardPage.LOGOUT_BUTTON),
                Wait.demoPause()
        );
    }
}
