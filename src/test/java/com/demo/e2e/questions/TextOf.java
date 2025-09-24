package com.demo.e2e.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;

public class TextOf implements Question<String> {

    private final Target target;

    public TextOf(Target target) {
        this.target = target;
    }

    @Override
    public String answeredBy(Actor actor) {
        return target.resolveFor(actor).getText();
    }

    public static TextOf element(Target target) {
        return new TextOf(target);
    }
}
