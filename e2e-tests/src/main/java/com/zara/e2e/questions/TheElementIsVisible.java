package com.zara.e2e.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Visibility;
import net.serenitybdd.screenplay.targets.Target;

/**
 * Verifica la visibilidad de un elemento.
 */
public class TheElementIsVisible {

    private TheElementIsVisible() { }

    public static Question<Boolean> of(Target target) {
        return Visibility.of(target).asBoolean();
    }
}
