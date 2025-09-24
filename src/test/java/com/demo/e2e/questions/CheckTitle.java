package com.demo.e2e.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;

public class CheckTitle implements Question<String> {

    private final Target target;

    public CheckTitle(Target target) {
        this.target = target;
    }

    @Override
    public String answeredBy(Actor actor) {
        return target.resolveFor(actor).getText();
    }

    public static CheckTitle value(Target target) {
        return new CheckTitle(target);
    }
}
