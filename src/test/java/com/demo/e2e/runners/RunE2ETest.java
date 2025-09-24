package com.demo.e2e.runners;

import net.serenitybdd.junit.runners.SerenityRunner;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.GivenWhenThen;
import net.serenitybdd.screenplay.questions.Text;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.WebDriver;
import net.thucydides.core.annotations.Managed;

import com.demo.e2e.questions.CheckTitle;
import com.demo.e2e.ui.HomePage;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.containsString;

@RunWith(SerenityRunner.class)
public class RunE2ETest {

    @Managed(driver = "chrome")
    WebDriver browser;

    Actor actor = Actor.named("Vinicio");

    @Before
    public void setUp() {
        actor.can(BrowseTheWeb.with(browser));
    }

    @Test
    public void completePurchaseFlow() {
        actor.attemptsTo(
            Click.on(HomePage.PRODUCT_1),
            Click.on(HomePage.ADD_TO_CART_BUTTON),
            Click.on(HomePage.PRODUCT_2),
            Click.on(HomePage.ADD_TO_CART_BUTTON),
            Click.on(HomePage.CART_LINK),
            Click.on(HomePage.PLACE_ORDER_BUTTON),
            Enter.theValue("Vinicio").into(HomePage.INPUT_NAME),
            Enter.theValue("Ecuador").into(HomePage.INPUT_COUNTRY),
            Enter.theValue("Quito").into(HomePage.INPUT_CITY),
            Enter.theValue("1234567890").into(HomePage.INPUT_CARD),
            Enter.theValue("09").into(HomePage.INPUT_MONTH),
            Enter.theValue("2025").into(HomePage.INPUT_YEAR),
            Click.on(HomePage.PURCHASE_BUTTON)
        );

        // Validar confirmación de compra
        actor.should(
            seeThat(CheckTitle.value(HomePage.CONFIRM_MESSAGE), containsString("Thank you"))
        );
    }
}
