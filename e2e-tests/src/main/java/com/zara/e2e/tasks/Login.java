package com.zara.e2e.tasks;

import com.zara.e2e.interactions.ClearAndType;
import com.zara.e2e.interactions.Wait;
import com.zara.e2e.userinterfaces.LoginPage;
import com.zara.e2e.utils.ActorMemory;
import com.zara.e2e.utils.Credentials;
import com.zara.e2e.interactions.TypeSecret;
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

    /** Logs in with the administrator credentials taken from the environment. */
    public static Login asAdministrator() {
        return Tasks.instrumented(Login.class,
                Credentials.adminEmail(),
                Credentials.adminPassword());
    }

    /** Uses the administrator email with a password that is known to be wrong. */
    public static Login asAdministratorWithInvalidPassword() {
        return Tasks.instrumented(Login.class,
                Credentials.adminEmail(),
                "Invalid-" + Credentials.adminPassword() + "-x");
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.remember(ActorMemory.EMAIL, email);
        actor.attemptsTo(
                Open.url(LoginPage.URL),
                Wait.demoPause(),
                ClearAndType.the(email, LoginPage.EMAIL_INPUT),
                TypeSecret.into(LoginPage.PASSWORD_INPUT, password),
                Click.on(LoginPage.SUBMIT_BUTTON),
                Wait.demoPause()
        );
    }
}
