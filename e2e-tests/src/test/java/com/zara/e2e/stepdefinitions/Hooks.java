package com.zara.e2e.stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Hooks de Cucumber: configura el OnlineCast y el actor por defecto.
 * Entre escenarios limpia storage del navegador para evitar que una sesión
 * pasada deje al usuario ya logueado (que rompería pasos como
 * "Dado que estoy en la página de inicio de sesión").
 */
public class Hooks {

    private static final Logger LOG = LoggerFactory.getLogger(Hooks.class);

    @Before
    public void setUpScenario(Scenario scenario) {
        LOG.info("---------------------------------------------------------------");
        LOG.info(" Escenario: {}", scenario.getName());
        LOG.info("---------------------------------------------------------------");
        OnStage.setTheStage(new OnlineCast());
        Actor usuario = OnStage.theActorCalled("Usuario");
        try {
            WebDriver driver = BrowseTheWeb.as(usuario).getDriver();
            try {
                driver.manage().window().maximize();
            } catch (Exception ignored) {
                // En headless puede fallar maximize
            }
            // Si venimos de un escenario anterior con token en localStorage,
            // el frontend redirige automáticamente al dashboard al pedir el
            // login. Limpiamos storage navegando a about:blank primero (en
            // chrome no se puede ejecutar JS en páginas data: o chrome://).
            try {
                driver.get("about:blank");
            } catch (Exception ignored) { }
        } catch (Exception ignored) {
            // El driver aún no está activo: se crea al primer uso real.
        }
    }

    @After
    public void tearDownScenario(Scenario scenario) {
        LOG.info("Fin escenario: {} -> {}", scenario.getName(), scenario.getStatus());
        try {
            Actor usuario = OnStage.theActorInTheSpotlight();
            WebDriver driver = BrowseTheWeb.as(usuario).getDriver();
            // Navegamos a una URL del mismo origen para poder limpiar storage.
            try {
                driver.get(com.zara.e2e.utils.Constants.BASE_URL + "/index.html");
                ((JavascriptExecutor) driver).executeScript(
                        "try { window.localStorage.clear(); window.sessionStorage.clear(); } catch(e) {}"
                );
            } catch (Exception ignored) { }
        } catch (Exception ignored) { }
        OnStage.drawTheCurtain();
    }
}
