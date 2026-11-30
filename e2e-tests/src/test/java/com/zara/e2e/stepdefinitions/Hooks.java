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
import java.util.ArrayList;
import java.util.List;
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
        ScenarioData.start();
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
                driver.get(com.zara.e2e.utils.Constants.BASE_URL + "/index.html");
                ((JavascriptExecutor) driver).executeScript(
                        "window.localStorage.clear(); window.sessionStorage.clear();");
            } catch (Exception ignored) { }
        } catch (Exception ignored) {
            // El driver aún no está activo: se crea al primer uso real.
        }
    }

    @After
    public void tearDownScenario(Scenario scenario) {
        LOG.info("Fin escenario: {} -> {}", scenario.getName(), scenario.getStatus());
        List<String> cleanupErrors = new ArrayList<>();
        try {
            Actor usuario = OnStage.theActorInTheSpotlight();
            WebDriver driver = BrowseTheWeb.as(usuario).getDriver();
            // API calls use the same authenticated session as the browser. Find by an
            // exact, scenario-generated name; never delete a pre-existing fixed name.
            for (ScenarioData.Created item : ScenarioData.reverseDependencyOrder()) {
                try {
                    driver.get(com.zara.e2e.utils.Constants.BASE_URL + "/pages/dashboard.html");
                    List<String> ids = ScenarioData.idsFor(driver, item.resource(), item.name());
                    for (String id : ids) {
                        Object result = ((JavascriptExecutor) driver).executeAsyncScript("""
                            const resource = arguments[0], id = arguments[1], done = arguments[arguments.length - 1];
                            window.zaraApi.request('/api/v1/' + resource + '/' + encodeURIComponent(id), {method:'DELETE'})
                              .then(() => done('deleted')).catch(error => done('error: ' + error.message));
                            """, item.resource(), id);
                        if (!"deleted".equals(result)) {
                            throw new IllegalStateException("No se eliminó el ID " + id + ": " + result);
                        }
                    }
                    if (!ScenarioData.idsFor(driver, item.resource(), item.name()).isEmpty()) {
                        throw new IllegalStateException("Persisten registros con el nombre reservado");
                    }
                    LOG.info("Limpieza {} {}: {} ID(s) eliminados", item.resource(), item.name(), ids.size());
                } catch (Exception ex) {
                    cleanupErrors.add(item.resource() + "/" + item.name() + ": " + ex.getMessage());
                }
            }
            // Navegamos a una URL del mismo origen para poder limpiar storage.
            try {
                driver.get(com.zara.e2e.utils.Constants.BASE_URL + "/index.html");
                ((JavascriptExecutor) driver).executeScript(
                        "try { window.localStorage.clear(); window.sessionStorage.clear(); } catch(e) {}"
                );
            } catch (Exception ignored) { }
        } catch (Exception ex) {
            cleanupErrors.add(ex.getMessage());
        } finally {
            ScenarioData.clear();
            OnStage.drawTheCurtain();
        }
        if (!cleanupErrors.isEmpty()) {
            throw new AssertionError("No se pudo limpiar datos del escenario: " + cleanupErrors);
        }
    }
}
