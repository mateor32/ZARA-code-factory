package com.zara.e2e.tasks;

import com.zara.e2e.interactions.ClearAndType;
import com.zara.e2e.interactions.Wait;
import com.zara.e2e.userinterfaces.LoginPage;
import com.zara.e2e.utils.ActorMemory;
import com.zara.e2e.utils.Constants;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Open;

/**
 * Ingresa credenciales y hace login.
 */
public class Login implements Task {

    private final String email;
    private final String password;

    public Login(String email, String password) {
        this.email = email;
        this.password = password;
    }

    public static Login withCredentials(String email, String password) {
        return Tasks.instrumented(Login.class, email, password);
    }

    public static Login asDefaultAdmin() {
        return Tasks.instrumented(Login.class,
                Constants.DEFAULT_ADMIN_EMAIL,
                Constants.DEFAULT_ADMIN_PASSWORD);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.remember(ActorMemory.EMAIL, email);
        actor.remember(ActorMemory.PASSWORD, password);
        actor.attemptsTo(
                Open.url(LoginPage.URL),
                Wait.demoPause(),
                ClearAndType.the(email, LoginPage.EMAIL_INPUT),
                ClearAndType.the(password, LoginPage.PASSWORD_INPUT),
                Click.on(LoginPage.SUBMIT_BUTTON),
                Wait.demoPause()
        );
    }
}
