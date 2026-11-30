package com.zara.e2e.tasks;

import com.zara.e2e.interactions.Wait;
import com.zara.e2e.userinterfaces.RolesPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import org.openqa.selenium.Alert;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

/**
 * Elimina un rol por su nombre (confirma el diálogo si aparece).
 */
public class DeleteRole implements Task {

    private final String name;

    public DeleteRole(String name) { this.name = name; }

    public static DeleteRole named(String name) {
        return Tasks.instrumented(DeleteRole.class, name);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(RolesPage.deleteButtonForRow(name))
        );
        try {
            WebDriver driver = BrowseTheWeb.as(actor).getDriver();
            Alert alert = new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.alertIsPresent());
            alert.accept();
        } catch (NoAlertPresentException ignored) {
            // El frontend puede no mostrar confirm en algunos navegadores
        }
        actor.attemptsTo(Wait.demoPause());
    }
}
