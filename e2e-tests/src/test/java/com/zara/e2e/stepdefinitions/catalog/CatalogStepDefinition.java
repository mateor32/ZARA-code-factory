package com.zara.e2e.stepdefinitions.catalog;

import com.zara.e2e.interactions.WaitForMessage;
import com.zara.e2e.models.TestData;
import com.zara.e2e.questions.TheCategoryList;
import com.zara.e2e.questions.TheMessage;
import com.zara.e2e.tasks.CreateCategory;
import com.zara.e2e.tasks.CreateTemplate;
import com.zara.e2e.tasks.NavigateTo;
import com.zara.e2e.userinterfaces.CategoriesPage;
import com.zara.e2e.userinterfaces.TemplatesPage;
import com.zara.e2e.utils.ActorMemory;
import com.zara.e2e.stepdefinitions.ScenarioData;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.By;

public class CatalogStepDefinition {

    // Success messages shown by the frontend (the UI is in Spanish).
    private static final String CATEGORY_CREATED_MESSAGE = "Categoría creada correctamente";
    private static final String TEMPLATE_CREATED_MESSAGE = "Template creado correctamente";

    // --- Categories ----------------------------------------------------------

    @Given("I am on the categories section")
    public void iAmOnTheCategoriesSection() {
        OnStage.theActorInTheSpotlight().attemptsTo(NavigateTo.the(NavigateTo.Section.CATEGORIES));
    }

    @When("I create a category with a unique name")
    public void iCreateACategoryWithAUniqueName() {
        String name = TestData.uniqueCategoryName();
        OnStage.theActorInTheSpotlight().remember(ActorMemory.LAST_CATEGORY, name);
        ScenarioData.track("categorias", name);
        OnStage.theActorInTheSpotlight().attemptsTo(CreateCategory.withName(name));
    }

    @When("I create a category named {string}")
    public void iCreateACategoryNamed(String name) {
        name = TestData.uniqueName(name);
        OnStage.theActorInTheSpotlight().remember(ActorMemory.LAST_CATEGORY, name);
        ScenarioData.track("categorias", name);
        OnStage.theActorInTheSpotlight().attemptsTo(CreateCategory.withName(name));
    }

    @Then("the created category should appear in the categories list")
    public void theCreatedCategoryShouldAppearInTheCategoriesList() {
        String name = OnStage.theActorInTheSpotlight().recall(ActorMemory.LAST_CATEGORY);
        Question<Boolean> containsIt = TheCategoryList.containsName(name);
        OnStage.theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(CategoriesPage.SUCCESS_MESSAGE, WebElementStateMatchers.containsText(CATEGORY_CREATED_MESSAGE)),
                Ensure.that(TheMessage.displayedOn(CategoriesPage.SUCCESS_MESSAGE)).containsIgnoringCase(CATEGORY_CREATED_MESSAGE),
                WaitUntil.the(CategoriesPage.rowByName(name), WebElementStateMatchers.isVisible()),
                Ensure.that(containsIt).isTrue()
        );
    }

    @Then("I should see a categories message containing {string}")
    public void iShouldSeeACategoriesMessageContaining(String fragment) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                WaitForMessage.toAppear(CategoriesPage.MESSAGE),
                Ensure.that(TheMessage.displayedOn(CategoriesPage.MESSAGE)).containsIgnoringCase(fragment)
        );
    }

    // --- Templates -----------------------------------------------------------

    @Given("I am on the templates section")
    public void iAmOnTheTemplatesSection() {
        OnStage.theActorInTheSpotlight().attemptsTo(NavigateTo.the(NavigateTo.Section.TEMPLATES));
    }

    @When("I create a template with a unique name")
    public void iCreateATemplateWithAUniqueName() {
        String name = TestData.uniqueTemplateName();
        OnStage.theActorInTheSpotlight().remember(ActorMemory.LAST_TEMPLATE, name);
        if (!ScenarioData.idsFor(BrowseTheWeb.as(OnStage.theActorInTheSpotlight()).getDriver(),
                "templates", name).isEmpty()) {
            throw new AssertionError("The reserved name already existed before the scenario: " + name);
        }
        ScenarioData.track("templates", name);
        OnStage.theActorInTheSpotlight().attemptsTo(CreateTemplate.withName(name));
    }

    @When("I create a template named {string} with category {string}")
    public void iCreateATemplateNamedWithCategory(String name, String categoryName) {
        name = TestData.uniqueName(name);
        String createdCategory = OnStage.theActorInTheSpotlight().recall(ActorMemory.LAST_CATEGORY);
        if (createdCategory == null || !createdCategory.startsWith(categoryName + " ")) {
            throw new AssertionError("The template category was not created in this scenario: " + categoryName);
        }
        OnStage.theActorInTheSpotlight().remember(ActorMemory.LAST_TEMPLATE, name);
        ScenarioData.track("templates", name);
        OnStage.theActorInTheSpotlight().attemptsTo(CreateTemplate.withNameAndCategory(name, createdCategory));
    }

    @Then("the created template should appear in the templates list")
    public void theCreatedTemplateShouldAppearInTheTemplatesList() {
        String name = OnStage.theActorInTheSpotlight().recall(ActorMemory.LAST_TEMPLATE);
        String categoryName = OnStage.theActorInTheSpotlight().recall(ActorMemory.LAST_CATEGORY);
        String categoryId = BrowseTheWeb.as(OnStage.theActorInTheSpotlight()).getDriver()
                .findElement(By.xpath("//option[normalize-space()='" + categoryName + "']"))
                .getAttribute("value");
        OnStage.theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(TemplatesPage.SUCCESS_MESSAGE, WebElementStateMatchers.containsText(TEMPLATE_CREATED_MESSAGE)),
                Ensure.that(TheMessage.displayedOn(TemplatesPage.SUCCESS_MESSAGE)).containsIgnoringCase(TEMPLATE_CREATED_MESSAGE),
                WaitUntil.the(TemplatesPage.rowByName(name), WebElementStateMatchers.isVisible()),
                Ensure.that(Text.of(TemplatesPage.rowByName(name))).contains(name),
                Ensure.that(Text.of(TemplatesPage.categoryForRow(name))).isEqualTo(categoryId)
        );
    }

    @Then("I should see a templates message containing {string}")
    public void iShouldSeeATemplatesMessageContaining(String fragment) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(TemplatesPage.ERROR_MESSAGE, WebElementStateMatchers.isVisible()),
                Ensure.that(TheMessage.displayedOn(TemplatesPage.ERROR_MESSAGE)).containsIgnoringCase(fragment)
        );
        String name = OnStage.theActorInTheSpotlight().recall(ActorMemory.LAST_TEMPLATE);
        if (!ScenarioData.idsFor(BrowseTheWeb.as(OnStage.theActorInTheSpotlight()).getDriver(),
                "templates", name).isEmpty()) {
            throw new AssertionError("The template without category was unexpectedly created: " + name);
        }
    }
}
