package com.zara.e2e.tasks;

import com.zara.e2e.utils.Constants;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Open;

/**
 * Abre una URL del frontend por ruta relativa.
 */
public class OpenPage implements Task {

    private final String path;

    public OpenPage(String path) { this.path = path; }

    public static OpenPage at(String path) {
        return Tasks.instrumented(OpenPage.class, path);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Open.url(Constants.BASE_URL + path));
    }
}
