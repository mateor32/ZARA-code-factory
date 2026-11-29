package com.zara.e2e.tasks;

import com.zara.e2e.interactions.ClearAndType;
import com.zara.e2e.interactions.Wait;
import com.zara.e2e.userinterfaces.CategoriesPage;
import com.zara.e2e.utils.ActorMemory;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

/**
 * Crea una nueva categoría.
 */
public class CreateCategory implements Task {

    private final String name;
    private final String description;

    public CreateCategory(String name, String description) {
        this.name = name;
        this.description = description == null ? "" : description;
    }

    public static CreateCategory withName(String name) {
        return Tasks.instrumented(CreateCategory.class, name, "");
    }

    public static CreateCategory withNameAndDescription(String name, String description) {
        return Tasks.instrumented(CreateCategory.class, name, description);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.remember(ActorMemory.LAST_CATEGORY, name);
        actor.attemptsTo(
                ClearAndType.the(name, CategoriesPage.NAME_INPUT),
                ClearAndType.the(description, CategoriesPage.DESCRIPTION_INPUT),
                Click.on(CategoriesPage.CREATE_BUTTON),
                Wait.demoPause()
        );
    }
}
