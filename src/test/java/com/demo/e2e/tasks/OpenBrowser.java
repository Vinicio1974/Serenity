package com.demo.e2e.tasks;

import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class OpenBrowser implements Task {
    private String url;
    public OpenBrowser(String url) { this.url = url; }
    @Override
    public <T extends net.serenitybdd.screenplay.Actor> void performAs(T actor) {
        actor.attemptsTo(Open.url(url));
    }
    public static OpenBrowser at(String url) {
        return instrumented(OpenBrowser.class, url);
    }
}