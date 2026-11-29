package com.zara.e2e.tasks;

import com.zara.e2e.interactions.ClearAndType;
import com.zara.e2e.interactions.Wait;
import com.zara.e2e.userinterfaces.RolesPage;
import com.zara.e2e.utils.ActorMemory;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

/**
 * Crea un nuevo rol desde la página de roles.
 */
public class CreateRole implements Task {

    private final String name;
    private final String description;

    public CreateRole(String name, String description) {
        this.name = name;
        this.description = description == null ? "" : description;
    }

    public static CreateRole withName(String name) {
        return Tasks.instrumented(CreateRole.class, name, "");
    }

    public static CreateRole withNameAndDescription(String name, String description) {
        return Tasks.instrumented(CreateRole.class, name, description);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.remember(ActorMemory.LAST_ROLE, name);
        actor.attemptsTo(
                ClearAndType.the(name, RolesPage.NAME_INPUT),
                ClearAndType.the(description, RolesPage.DESCRIPTION_INPUT),
                Click.on(RolesPage.CREATE_BUTTON),
                Wait.demoPause()
        );
    }
}
