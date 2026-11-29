package com.zara.e2e.questions;

import com.zara.e2e.userinterfaces.CategoriesPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

/**
 * Verifica el contenido de la tabla de categorías.
 */
public class TheCategoryList {

    private TheCategoryList() { }

    public static Question<Boolean> containsName(String name) {
        return actor -> {
            try {
                String rowText = Text.of(CategoriesPage.rowByName(name)).answeredBy(actor);
                return rowText != null && rowText.contains(name);
            } catch (Exception ex) {
                return false;
            }
        };
    }

    public static Question<String> asText() {
        return Text.of(CategoriesPage.TABLE_BODY);
    }
}
