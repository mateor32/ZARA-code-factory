package com.zara.e2e.stepdefinitions.catalogo;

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
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.serenitybdd.screenplay.matchers.WebElementStateMatchers;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.By;

public class CatalogoStepDefinition {

    // --- Categorías ----------------------------------------------------------

    @Dado("que estoy en la sección de categorías")
    public void queEstoyEnLaSeccionDeCategorias() {
        OnStage.theActorInTheSpotlight().attemptsTo(NavigateTo.the(NavigateTo.Section.CATEGORIES));
    }

    @Cuando("creo una categoría con nombre único")
    public void creoCategoriaNombreUnico() {
        String name = TestData.uniqueCategoryName();
        OnStage.theActorInTheSpotlight().remember(ActorMemory.LAST_CATEGORY, name);
        ScenarioData.track("categorias", name);
        OnStage.theActorInTheSpotlight().attemptsTo(CreateCategory.withName(name));
    }

    @Cuando("creo una categoría llamada {string}")
    public void creoCategoriaLlamada(String name) {
        name = TestData.uniqueName(name);
        OnStage.theActorInTheSpotlight().remember(ActorMemory.LAST_CATEGORY, name);
        ScenarioData.track("categorias", name);
        OnStage.theActorInTheSpotlight().attemptsTo(CreateCategory.withName(name));
    }

    @Entonces("la categoría creada debería aparecer en la lista de categorías")
    public void laCategoriaCreadaDeberiaAparecer() {
        String name = OnStage.theActorInTheSpotlight().recall(ActorMemory.LAST_CATEGORY);
        Question<Boolean> containsIt = TheCategoryList.containsName(name);
        OnStage.theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(CategoriesPage.SUCCESS_MESSAGE, WebElementStateMatchers.containsText("Categoría creada correctamente")),
                Ensure.that(TheMessage.displayedOn(CategoriesPage.SUCCESS_MESSAGE)).containsIgnoringCase("Categoría creada correctamente"),
                WaitUntil.the(CategoriesPage.rowByName(name), WebElementStateMatchers.isVisible()),
                Ensure.that(containsIt).isTrue()
        );
    }

    @Entonces("debería ver un mensaje de categorías que contenga {string}")
    public void deberiaVerMensajeCategorias(String fragmento) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                WaitForMessage.toAppear(CategoriesPage.MESSAGE),
                Ensure.that(TheMessage.displayedOn(CategoriesPage.MESSAGE)).containsIgnoringCase(fragmento)
        );
    }

    // --- Templates -----------------------------------------------------------

    @Dado("que estoy en la sección de templates")
    public void queEstoyEnLaSeccionDeTemplates() {
        OnStage.theActorInTheSpotlight().attemptsTo(NavigateTo.the(NavigateTo.Section.TEMPLATES));
    }

    @Cuando("creo un template con nombre único")
    public void creoTemplateNombreUnico() {
        String name = TestData.uniqueTemplateName();
        OnStage.theActorInTheSpotlight().remember(ActorMemory.LAST_TEMPLATE, name);
        if (!ScenarioData.idsFor(BrowseTheWeb.as(OnStage.theActorInTheSpotlight()).getDriver(),
                "templates", name).isEmpty()) {
            throw new AssertionError("El nombre reservado ya existe antes del escenario: " + name);
        }
        ScenarioData.track("templates", name);
        OnStage.theActorInTheSpotlight().attemptsTo(CreateTemplate.withName(name));
    }

    @Cuando("creo un template con nombre {string} y categoría {string}")
    public void creoTemplateConCategoria(String name, String categoryName) {
        name = TestData.uniqueName(name);
        String createdCategory = OnStage.theActorInTheSpotlight().recall(ActorMemory.LAST_CATEGORY);
        if (createdCategory == null || !createdCategory.startsWith(categoryName + " ")) {
            throw new AssertionError("La categoría del template no fue creada en este escenario: " + categoryName);
        }
        OnStage.theActorInTheSpotlight().remember(ActorMemory.LAST_TEMPLATE, name);
        ScenarioData.track("templates", name);
        OnStage.theActorInTheSpotlight().attemptsTo(CreateTemplate.withNameAndCategory(name, createdCategory));
    }

    @Entonces("el template creado debería aparecer en la lista de templates")
    public void elTemplateCreadoDeberiaAparecer() {
        String name = OnStage.theActorInTheSpotlight().recall(ActorMemory.LAST_TEMPLATE);
        String categoryName = OnStage.theActorInTheSpotlight().recall(ActorMemory.LAST_CATEGORY);
        String categoryId = BrowseTheWeb.as(OnStage.theActorInTheSpotlight()).getDriver()
                .findElement(By.xpath("//option[normalize-space()='" + categoryName + "']"))
                .getAttribute("value");
        OnStage.theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(TemplatesPage.SUCCESS_MESSAGE, WebElementStateMatchers.containsText("Template creado correctamente")),
                Ensure.that(TheMessage.displayedOn(TemplatesPage.SUCCESS_MESSAGE)).containsIgnoringCase("Template creado correctamente"),
                WaitUntil.the(TemplatesPage.rowByName(name), WebElementStateMatchers.isVisible()),
                Ensure.that(Text.of(TemplatesPage.rowByName(name))).contains(name),
                Ensure.that(Text.of(TemplatesPage.categoryForRow(name))).isEqualTo(categoryId)
        );
    }

    @Entonces("debería ver un mensaje de templates que contenga {string}")
    public void deberiaVerMensajeTemplates(String fragmento) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(TemplatesPage.ERROR_MESSAGE, WebElementStateMatchers.isVisible()),
                Ensure.that(TheMessage.displayedOn(TemplatesPage.ERROR_MESSAGE)).containsIgnoringCase(fragmento)
        );
        String name = OnStage.theActorInTheSpotlight().recall(ActorMemory.LAST_TEMPLATE);
        if (!ScenarioData.idsFor(BrowseTheWeb.as(OnStage.theActorInTheSpotlight()).getDriver(),
                "templates", name).isEmpty()) {
            throw new AssertionError("Se creó inesperadamente el template sin categoría: " + name);
        }
    }
}
