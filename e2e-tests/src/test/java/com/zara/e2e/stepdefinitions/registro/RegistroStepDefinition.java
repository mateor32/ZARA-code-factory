package com.zara.e2e.stepdefinitions.registro;

import com.zara.e2e.models.TestData;
import com.zara.e2e.questions.TheMessage;
import com.zara.e2e.tasks.OpenPage;
import com.zara.e2e.tasks.RegisterUser;
import com.zara.e2e.userinterfaces.RegisterPage;
import com.zara.e2e.utils.ActorMemory;
import com.zara.e2e.utils.Constants;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

public class RegistroStepDefinition {

    @Dado("que estoy en la página de registro")
    public void queEstoyEnLaPaginaDeRegistro() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                OpenPage.at(Constants.PATH_REGISTER)
        );
    }

    @Cuando("completo el formulario de registro con datos únicos")
    public void completoFormularioConDatosUnicos() {
        String name     = TestData.uniqueName("Usuario");
        String email    = TestData.uniqueEmail();
        String password = TestData.uniquePassword();

        OnStage.theActorInTheSpotlight().remember(ActorMemory.NAME, name);
        OnStage.theActorInTheSpotlight().remember(ActorMemory.EMAIL, email);
        OnStage.theActorInTheSpotlight().remember(ActorMemory.PASSWORD, password);

        OnStage.theActorInTheSpotlight().attemptsTo(
                RegisterUser.withData(name, email, password)
        );
    }

    @Cuando("completo el formulario de registro con {string}, {string} y {string}")
    public void completoFormularioConDatos(String name, String email, String password) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                RegisterUser.withData(name, email, password)
        );
    }

    @Cuando("completo el formulario de registro con contraseñas que no coinciden")
    public void completoFormularioContrasenasNoCoinciden() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                RegisterUser.withMismatchedPasswords(
                        TestData.uniqueName("Usuario"),
                        TestData.uniqueEmail(),
                        "Password123!",
                        "Password456!"
                )
        );
    }

    @Entonces("debería ver un mensaje de registro que contenga {string}")
    public void deberiaVerMensajeDeRegistro(String fragmento) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(RegisterPage.ERROR_MESSAGE, WebElementStateMatchers.isVisible()),
                Ensure.that(TheMessage.displayedOn(RegisterPage.ERROR_MESSAGE)).containsIgnoringCase(fragmento)
        );
    }
}
