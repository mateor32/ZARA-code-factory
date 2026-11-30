package com.zara.e2e.stepdefinitions.autenticacion;

import com.zara.e2e.interactions.WaitForMessage;
import com.zara.e2e.questions.TheCurrentPage;
import com.zara.e2e.questions.TheMessage;
import com.zara.e2e.tasks.Login;
import com.zara.e2e.tasks.Logout;
import com.zara.e2e.tasks.OpenPage;
import com.zara.e2e.userinterfaces.DashboardPage;
import com.zara.e2e.userinterfaces.LoginPage;
import com.zara.e2e.utils.Constants;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.waits.WaitUntil;

public class AutenticacionStepDefinition {

    @Dado("que estoy en la página de inicio de sesión")
    public void queEstoyEnLaPaginaDeInicioDeSesion() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                OpenPage.at(Constants.PATH_LOGIN)
        );
    }

    @Cuando("ingreso las credenciales {string} y {string}")
    public void ingresoLasCredenciales(String email, String password) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Login.withCredentials(email, password)
        );
    }

    @Cuando("inicio sesión como administrador por defecto")
    public void inicioSesionComoAdministrador() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Login.asDefaultAdmin()
        );
    }

    @Entonces("debería ver el dashboard")
    public void deberiaVerElDashboard() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                WaitForMessage.toAppear(DashboardPage.TITLE),
                Ensure.that(TheCurrentPage.url()).contains("dashboard")
        );
    }

    @Entonces("debería ver un mensaje de login que contenga {string}")
    public void deberiaVerMensajeLoginConteniendo(String fragmento) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(LoginPage.ERROR_MESSAGE, WebElementStateMatchers.isVisible()),
                Ensure.that(TheMessage.displayedOn(LoginPage.ERROR_MESSAGE)).containsIgnoringCase(fragmento)
        );
    }

    @Cuando("cierro la sesión")
    public void cierroLaSesion() {
        OnStage.theActorInTheSpotlight().attemptsTo(Logout.now());
    }

    @Entonces("debería volver a la página de inicio de sesión")
    public void deberiaVolverAlLogin() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Ensure.that(TheCurrentPage.url()).contains("index.html")
        );
    }

    @Y("hago clic en el enlace de registro")
    public void hagoClickEnEnlaceRegistro() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                Click.on(LoginPage.REGISTER_LINK)
        );
    }
}
