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
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;

public class RolesStepDefinition {

    // Success message shown by the frontend (the UI is in Spanish).
    private static final String ROLE_CREATED_MESSAGE = "Rol creado correctamente";

    @Given("I am on the roles section")
    public void iAmOnTheRolesSection() {
        OnStage.theActorInTheSpotlight().attemptsTo(NavigateTo.the(NavigateTo.Section.ROLES));
    }

    @When("I create a new role with a unique name")
    public void iCreateANewRoleWithAUniqueName() {
        String name = TestData.uniqueRoleName();
        OnStage.theActorInTheSpotlight().remember(ActorMemory.LAST_ROLE, name);
        ScenarioData.track("roles", name);
        OnStage.theActorInTheSpotlight().attemptsTo(CreateRole.withName(name));
    }

    @When("I create a new role named {string}")
    public void iCreateANewRoleNamed(String name) {
        name = TestData.uniqueName(name);
        OnStage.theActorInTheSpotlight().remember(ActorMemory.LAST_ROLE, name);
        ScenarioData.track("roles", name);
        OnStage.theActorInTheSpotlight().attemptsTo(CreateRole.withName(name));
    }

    @When("I create a role named {string} with description {string}")
    public void iCreateARoleNamedWithDescription(String name, String description) {
        name = TestData.uniqueName(name);
        OnStage.theActorInTheSpotlight().remember(ActorMemory.LAST_ROLE, name);
        OnStage.theActorInTheSpotlight().remember(ActorMemory.LAST_ROLE_DESCRIPTION, description);
        ScenarioData.track("roles", name);
        OnStage.theActorInTheSpotlight().attemptsTo(
                CreateRole.withNameAndDescription(name, description)
        );
    }

    @Then("the created role should appear in the roles list")
    public void theCreatedRoleShouldAppearInTheRolesList() {
        String name = OnStage.theActorInTheSpotlight().recall(ActorMemory.LAST_ROLE);
        Question<Boolean> containsIt = TheRoleList.containsName(name);
        OnStage.theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(RolesPage.SUCCESS_MESSAGE, WebElementStateMatchers.containsText(ROLE_CREATED_MESSAGE)),
                Ensure.that(TheMessage.displayedOn(RolesPage.SUCCESS_MESSAGE)).containsIgnoringCase(ROLE_CREATED_MESSAGE),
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

    @Then("I should see a roles message containing {string}")
    public void iShouldSeeARolesMessageContaining(String fragment) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                WaitForMessage.toAppear(RolesPage.MESSAGE),
                Ensure.that(TheMessage.displayedOn(RolesPage.MESSAGE)).containsIgnoringCase(fragment)
        );
    }

    @And("I delete the created role")
    public void iDeleteTheCreatedRole() {
        String name = OnStage.theActorInTheSpotlight().recall(ActorMemory.LAST_ROLE);
        OnStage.theActorInTheSpotlight().attemptsTo(DeleteRole.named(name));
    }

    @Then("the created role should not appear in the roles list")
    public void theCreatedRoleShouldNotAppearInTheRolesList() {
        String name = OnStage.theActorInTheSpotlight().recall(ActorMemory.LAST_ROLE);
        Question<Boolean> containsIt = TheRoleList.containsName(name);
        OnStage.theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(RolesPage.rowByName(name), WebElementStateMatchers.isNotVisible()),
                Ensure.that(containsIt).isFalse()
        );
    }
}
