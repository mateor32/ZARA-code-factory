package com.zara.e2e.tasks;

import com.zara.e2e.interactions.ClearAndType;
import com.zara.e2e.interactions.Wait;
import com.zara.e2e.userinterfaces.TemplatesPage;
import com.zara.e2e.utils.ActorMemory;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.SelectFromOptions;

/**
 * Crea un nuevo template, opcionalmente asociado a una categoría.
 */
public class CreateTemplate implements Task {

    private final String name;
    private final String categoryName;
    private final String description;

    public CreateTemplate(String name, String categoryName, String description) {
        this.name = name;
        this.categoryName = categoryName;
        this.description = description == null ? "" : description;
    }

    public static CreateTemplate withName(String name) {
        return Tasks.instrumented(CreateTemplate.class, name, null, "");
    }

    public static CreateTemplate withNameAndCategory(String name, String categoryName) {
        return Tasks.instrumented(CreateTemplate.class, name, categoryName, "");
    }

    public static CreateTemplate withFullData(String name, String categoryName, String description) {
        return Tasks.instrumented(CreateTemplate.class, name, categoryName, description);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.remember(ActorMemory.LAST_TEMPLATE, name);
        actor.attemptsTo(ClearAndType.the(name, TemplatesPage.NAME_INPUT));
        if (categoryName != null && !categoryName.isBlank()) {
            actor.attemptsTo(
                    SelectFromOptions.byVisibleText(categoryName).from(TemplatesPage.CATEGORY_SELECT)
            );
        }
        actor.attemptsTo(
                ClearAndType.the(description, TemplatesPage.DESCRIPTION_INPUT),
                Click.on(TemplatesPage.CREATE_BUTTON),
                Wait.demoPause()
        );
    }
}
