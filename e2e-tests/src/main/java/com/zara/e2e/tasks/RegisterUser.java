package com.zara.e2e.tasks;

import com.zara.e2e.interactions.ClearAndType;
import com.zara.e2e.interactions.Wait;
import com.zara.e2e.userinterfaces.RegisterPage;
import com.zara.e2e.utils.ActorMemory;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

/**
 * Registra un nuevo usuario desde la página de registro.
 */
public class RegisterUser implements Task {

    private final String name;
    private final String email;
    private final String password;
    private final String confirm;

    public RegisterUser(String name, String email, String password, String confirm) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.confirm = confirm == null ? password : confirm;
    }

    public static RegisterUser withData(String name, String email, String password) {
        return Tasks.instrumented(RegisterUser.class, name, email, password, password);
    }

    public static RegisterUser withMismatchedPasswords(String name, String email,
                                                       String password, String confirm) {
        return Tasks.instrumented(RegisterUser.class, name, email, password, confirm);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.remember(ActorMemory.NAME, name);
        actor.remember(ActorMemory.EMAIL, email);
        actor.remember(ActorMemory.PASSWORD, password);
        actor.attemptsTo(
                Wait.demoPause(),
                ClearAndType.the(name, RegisterPage.NAME_INPUT),
                ClearAndType.the(email, RegisterPage.EMAIL_INPUT),
                ClearAndType.the(password, RegisterPage.PASSWORD_INPUT),
                ClearAndType.the(confirm, RegisterPage.PASSWORD_CONFIRM_INPUT),
                Click.on(RegisterPage.SUBMIT_BUTTON),
                Wait.demoPause()
        );
    }
}
