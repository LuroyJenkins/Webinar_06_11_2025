import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class MarketTests {

    @Test
    void purchaseTest(){
        open("https://www.saucedemo.com/");
        $("#user-name").setValue("standard_user");
        $("#password").setValue("secret_sauce");
        $("#login-button").click();
        $("#add-to-cart-sauce-labs-backpack").click();
        $("[data-test=shopping-cart-link]").click();
        $("#checkout").click();
        $("#first-name").setValue("Nikita");
        $("#last-name").setValue("Starkov");
        $("#postal-code").setValue("200600");
        $(".submit-button").click();
        $("[data-test=inventory-item-name").shouldHave(text("Sauce Labs Backpack"));
        $("#finish").click();
        $("[data-test=complete-header]").shouldHave(text("Thank you for your order!"));
        $("[data-test=pony-express]").shouldBe(visible);
        sleep(5000);
    }
}
