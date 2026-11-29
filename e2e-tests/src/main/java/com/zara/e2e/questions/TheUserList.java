package com.zara.e2e.questions;

import com.zara.e2e.userinterfaces.UsersPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

/**
 * Verifica el contenido de la tabla de usuarios.
 */
public class TheUserList {

    private TheUserList() { }

    /** Devuelve true si la tabla contiene una fila con el nombre indicado. */
    public static Question<Boolean> containsName(String name) {
        return actor -> {
            try {
                String rowText = Text.of(UsersPage.rowByName(name)).answeredBy(actor);
                return rowText != null && rowText.contains(name);
            } catch (Exception ex) {
                return false;
            }
        };
    }

    /** Devuelve el texto de todas las filas de la tabla, concatenado. */
    public static Question<String> asText() {
        return Text.of(UsersPage.TABLE_BODY);
    }
}
