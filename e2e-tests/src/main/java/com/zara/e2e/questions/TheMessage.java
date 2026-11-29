package com.zara.e2e.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.targets.Target;

/**
 * Lee el texto del mensaje de éxito/error visible en una página.
 */
public class TheMessage implements Question<String> {

    private final Target target;

    public TheMessage(Target target) { this.target = target; }

    public static TheMessage displayedOn(Target target) {
        return new TheMessage(target);
    }

    @Override
    public String answeredBy(Actor actor) {
        return Text.of(target).answeredBy(actor);
    }
}
