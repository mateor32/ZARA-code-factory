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
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.questions.Text;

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
        OnStage.theActorInTheSpotlight().attemptsTo(CreateCategory.withName(name));
    }

    @Cuando("creo una categoría llamada {string}")
    public void creoCategoriaLlamada(String name) {
        OnStage.theActorInTheSpotlight().remember(ActorMemory.LAST_CATEGORY, name);
        OnStage.theActorInTheSpotlight().attemptsTo(CreateCategory.withName(name));
    }

    @Entonces("la categoría creada debería aparecer en la lista de categorías")
    public void laCategoriaCreadaDeberiaAparecer() {
        String name = OnStage.theActorInTheSpotlight().recall(ActorMemory.LAST_CATEGORY);
        Question<Boolean> containsIt = TheCategoryList.containsName(name);
        OnStage.theActorInTheSpotlight().attemptsTo(
                WaitForMessage.toAppear(CategoriesPage.MESSAGE),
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
        OnStage.theActorInTheSpotlight().attemptsTo(CreateTemplate.withName(name));
    }

    @Cuando("creo un template con nombre {string} y categoría {string}")
    public void creoTemplateConCategoria(String name, String categoryName) {
        OnStage.theActorInTheSpotlight().remember(ActorMemory.LAST_TEMPLATE, name);
        OnStage.theActorInTheSpotlight().attemptsTo(CreateTemplate.withNameAndCategory(name, categoryName));
    }

    @Entonces("el template creado debería aparecer en la lista de templates")
    public void elTemplateCreadoDeberiaAparecer() {
        String name = OnStage.theActorInTheSpotlight().recall(ActorMemory.LAST_TEMPLATE);
        OnStage.theActorInTheSpotlight().attemptsTo(
                WaitForMessage.toAppear(TemplatesPage.MESSAGE),
                Ensure.that(Text.of(TemplatesPage.rowByName(name))).contains(name)
        );
    }

    @Entonces("debería ver un mensaje de templates que contenga {string}")
    public void deberiaVerMensajeTemplates(String fragmento) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                WaitForMessage.toAppear(TemplatesPage.MESSAGE),
                Ensure.that(TheMessage.displayedOn(TemplatesPage.MESSAGE)).containsIgnoringCase(fragmento)
        );
    }
}
