package web_tests.pages;
import com.codeborne.selenide.Condition;
import static com.codeborne.selenide.Condition.attribute;
import static com.codeborne.selenide.Selenide.$;

public class RegistrationPage {

    public void shouldBeVisible(String locator) {
        $(locator).shouldBe(Condition.visible);
    }

    public void checkTextIsCorrect(String locator, String expectedText){
        $(locator).shouldHave(Condition.text(expectedText));
    }

    public void checkPlaceholder(String locator, String expectedText) {
        $(locator).shouldHave(attribute("placeholder", expectedText));
    }

    public void checkValue(String locator, String expectedText) {
        $(locator).shouldHave(attribute("value", expectedText));
    }

    public void checkButtonIsDisabled(String locator) {
        $(locator).shouldBe(Condition.disabled);
    }

    public void checkButtonIsEnabled(String locator) {
        $(locator).shouldBe(Condition.enabled);
    }

    public void buttonClick(String locator) {
        $(locator).click();
    }

    public void valueInput(String locator, String value) {
        $(locator).sendKeys(value);
    }
}
