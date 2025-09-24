package com.demo.e2e.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class HomePage {
    public static final Target TITLE = Target.the("home page title")
                                             .located(By.cssSelector("title"));

    public static final Target PRODUCT_1 = Target.the("first product")
                                                 .located(By.xpath("(//a[@class='hrefch'])[1]"));
    public static final Target PRODUCT_2 = Target.the("second product")
                                                 .located(By.xpath("(//a[@class='hrefch'])[2]"));

    public static final Target ADD_TO_CART_BUTTON = Target.the("Add to Cart button")
                                                          .located(By.cssSelector(".btn-success"));
    public static final Target CART_LINK = Target.the("Cart link")
                                                 .located(By.id("cartur"));
    public static final Target PLACE_ORDER_BUTTON = Target.the("Place Order button")
                                                         .located(By.xpath("//button[text()='Place Order']"));

    public static final Target INPUT_NAME = Target.the("Name input").located(By.id("name"));
    public static final Target INPUT_COUNTRY = Target.the("Country input").located(By.id("country"));
    public static final Target INPUT_CITY = Target.the("City input").located(By.id("city"));
    public static final Target INPUT_CARD = Target.the("Credit card input").located(By.id("card"));
    public static final Target INPUT_MONTH = Target.the("Month input").located(By.id("month"));
    public static final Target INPUT_YEAR = Target.the("Year input").located(By.id("year"));
    public static final Target PURCHASE_BUTTON = Target.the("Purchase button")
                                                      .located(By.xpath("//button[text()='Purchase']"));
    public static final Target CONFIRM_MESSAGE = Target.the("Confirmation message")
                                                       .located(By.cssSelector(".sweet-alert > h2"));
}
