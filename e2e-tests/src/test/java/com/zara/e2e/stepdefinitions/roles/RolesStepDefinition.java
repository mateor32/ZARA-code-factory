package com.zara.e2e.stepdefinitions.roles;

import com.zara.e2e.interactions.WaitForMessage;
import com.zara.e2e.models.TestData;
import com.zara.e2e.questions.TheMessage;
import com.zara.e2e.questions.TheRoleList;
import com.zara.e2e.tasks.CreateRole;
import com.zara.e2e.tasks.DeleteRole;
import com.zara.e2e.tasks.NavigateTo;
import com.zara.e2e.userinterfaces.RolesPage;
import com.zara.e2e.utils.ActorMemory;
import com.zara.e2e.stepdefinitions.ScenarioData;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;

public class RolesStepDefinition {

    @Dado("que estoy en la sección de roles")
    public void queEstoyEnLaSeccionDeRoles() {
        OnStage.theActorInTheSpotlight().attemptsTo(NavigateTo.the(NavigateTo.Section.ROLES));
    }

    @Cuando("creo un nuevo rol con nombre único")
    public void creoNuevoRolNombreUnico() {
        String name = TestData.uniqueRoleName();
        OnStage.theActorInTheSpotlight().remember(ActorMemory.LAST_ROLE, name);
        ScenarioData.track("roles", name);
        OnStage.theActorInTheSpotlight().attemptsTo(CreateRole.withName(name));
    }

    @Cuando("creo un nuevo rol llamado {string}")
    public void creoNuevoRolLlamado(String name) {
        name = TestData.uniqueName(name);
        OnStage.theActorInTheSpotlight().remember(ActorMemory.LAST_ROLE, name);
        ScenarioData.track("roles", name);
        OnStage.theActorInTheSpotlight().attemptsTo(CreateRole.withName(name));
    }

    @Cuando("creo un rol con nombre {string} y descripción {string}")
    public void creoRolConNombreYDescripcion(String name, String description) {
        name = TestData.uniqueName(name);
        OnStage.theActorInTheSpotlight().remember(ActorMemory.LAST_ROLE, name);
        OnStage.theActorInTheSpotlight().remember(ActorMemory.LAST_ROLE_DESCRIPTION, description);
        ScenarioData.track("roles", name);
        OnStage.theActorInTheSpotlight().attemptsTo(
                CreateRole.withNameAndDescription(name, description)
        );
    }

    @Entonces("el rol creado debería aparecer en la lista de roles")
    public void elRolCreadoDeberiaAparecerEnLaLista() {
        String name = OnStage.theActorInTheSpotlight().recall(ActorMemory.LAST_ROLE);
        Question<Boolean> containsIt = TheRoleList.containsName(name);
        OnStage.theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(RolesPage.SUCCESS_MESSAGE, WebElementStateMatchers.containsText("Rol creado correctamente")),
                Ensure.that(TheMessage.displayedOn(RolesPage.SUCCESS_MESSAGE)).containsIgnoringCase("Rol creado correctamente"),
                WaitUntil.the(RolesPage.rowByName(name), WebElementStateMatchers.isVisible()),
                Ensure.that(containsIt).isTrue()
        );
        String description = OnStage.theActorInTheSpotlight().recall(ActorMemory.LAST_ROLE_DESCRIPTION);
        if (description != null) {
            OnStage.theActorInTheSpotlight().attemptsTo(
                    Ensure.that(Text.of(RolesPage.descriptionForRow(name))).isEqualTo(description)
            );
        }
    }

    @Entonces("debería ver un mensaje de roles que contenga {string}")
    public void deberiaVerMensajeDeRolesQueContenga(String fragmento) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                WaitForMessage.toAppear(RolesPage.MESSAGE),
                Ensure.that(TheMessage.displayedOn(RolesPage.MESSAGE)).containsIgnoringCase(fragmento)
        );
    }

    @Y("elimino el rol creado")
    public void eliminoRolCreado() {
        String name = OnStage.theActorInTheSpotlight().recall(ActorMemory.LAST_ROLE);
        OnStage.theActorInTheSpotlight().attemptsTo(DeleteRole.named(name));
    }

    @Entonces("el rol creado no debería aparecer en la lista de roles")
    public void elRolCreadoNoDeberiaAparecerEnLaLista() {
        String name = OnStage.theActorInTheSpotlight().recall(ActorMemory.LAST_ROLE);
        Question<Boolean> containsIt = TheRoleList.containsName(name);
        OnStage.theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(RolesPage.rowByName(name), WebElementStateMatchers.isNotVisible()),
                Ensure.that(containsIt).isFalse()
        );
    }
}
