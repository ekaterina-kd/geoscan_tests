package web_tests.base;
import web_tests.pages.HomePage;
import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.open;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import config.TestConfig;
import web_tests.pages.RegistrationPage;


public class BaseUiTest {
    protected RegistrationPage registrationPage;

    @BeforeEach
    public void openSite() {
        open(TestConfig.getWebBaseUrl());
        HomePage homepage = new HomePage();
        homepage.clickButtonRegistration();
        registrationPage = new RegistrationPage();

    }

    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }
}
