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
 * Cucumber hooks: sets up the OnlineCast and the default actor.
 * Between scenarios it clears browser storage so that a previous session
 * does not leave the user already logged in (which would break steps like
 * "Given I am on the login page").
 */
public class Hooks {

    private static final Logger LOG = LoggerFactory.getLogger(Hooks.class);

    @Before
    public void setUpScenario(Scenario scenario) {
        ScenarioData.start();
        LOG.info("---------------------------------------------------------------");
        LOG.info(" Scenario: {}", scenario.getName());
        LOG.info("---------------------------------------------------------------");
        OnStage.setTheStage(new OnlineCast());
        Actor user = OnStage.theActorCalled("User");
        try {
            WebDriver driver = BrowseTheWeb.as(user).getDriver();
            try {
                driver.manage().window().maximize();
            } catch (Exception ignored) {
                // maximize may fail in headless mode
            }
            // If a previous scenario left a token in localStorage, the frontend
            // redirects straight to the dashboard when the login is requested.
            // Clear storage on a same-origin page first (Chrome cannot run JS on
            // data: or chrome:// pages).
            try {
                driver.get(com.zara.e2e.utils.Constants.BASE_URL + "/index.html");
                ((JavascriptExecutor) driver).executeScript(
                        "window.localStorage.clear(); window.sessionStorage.clear();");
            } catch (Exception ignored) { }
        } catch (Exception ignored) {
            // The driver is not active yet: it is created on first real use.
        }
    }

    @After
    public void tearDownScenario(Scenario scenario) {
        LOG.info("End of scenario: {} -> {}", scenario.getName(), scenario.getStatus());
        List<String> cleanupErrors = new ArrayList<>();
        try {
            Actor user = OnStage.theActorInTheSpotlight();
            WebDriver driver = BrowseTheWeb.as(user).getDriver();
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
                            throw new IllegalStateException("Could not delete ID " + id + ": " + result);
                        }
                    }
                    if (!ScenarioData.idsFor(driver, item.resource(), item.name()).isEmpty()) {
                        throw new IllegalStateException("Records with the reserved name still exist");
                    }
                    LOG.info("Cleanup {} {}: {} ID(s) deleted", item.resource(), item.name(), ids.size());
                } catch (Exception ex) {
                    cleanupErrors.add(item.resource() + "/" + item.name() + ": " + ex.getMessage());
                }
            }
            // Navigate to a same-origin URL so storage can be cleared.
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
            throw new AssertionError("Could not clean up scenario data: " + cleanupErrors);
        }
    }
}
