package web_tests.pages;
import com.codeborne.selenide.Condition;
import web_tests.data.RegistrationLocators;

import static com.codeborne.selenide.Selenide.$;

public class HomePage {
    public void clickButtonRegistration(){
        $(RegistrationLocators.BUTTON_REGISTRATION).shouldBe(Condition.visible).click();
    }
}
