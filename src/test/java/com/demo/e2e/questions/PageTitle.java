package com.demo.e2e.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.core.Serenity;

public class PageTitle implements Question<String> {

    @Override
    public String answeredBy(Actor actor) {
        return Serenity.getWebdriverManager().getCurrentDriver().getTitle();
    }

    public static PageTitle value() {
        return new PageTitle();
    }
}
