package web_tests.tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import web_tests.base.BaseUiTest;
import web_tests.data.RegistrationData;
import web_tests.data.RegistrationLocators;
import config.TestConfig;

public class RegistrationTest extends BaseUiTest {

    @Test
    @DisplayName("Проверка отображения и корректности текста заголовка")
    public  void testTitlePhoneNumber() {
        registrationPage.shouldBeVisible(RegistrationLocators.TITLE_PHONE_NUMBER);
        registrationPage.checkTextIsCorrect(RegistrationLocators.TITLE_PHONE_NUMBER, RegistrationData.TITLE_REGISTRATION_PAGE);
    }

    @Test
    @DisplayName("Проверка отображения и корректности текста описания")
    public void testDescription() {
        registrationPage.shouldBeVisible(RegistrationLocators.DESCRIPTION_REGISTRATION);
        registrationPage.checkTextIsCorrect(RegistrationLocators.DESCRIPTION_REGISTRATION, RegistrationData.DESCRIPTION_REGISTRATION_PAGE);
    }

    @Test
    @DisplayName("Проверка отображения и корректности текста поля ввода")
    public void testFieldPhoneNumber(){
        registrationPage.shouldBeVisible(RegistrationLocators.FIELD_PHONE_NUMBER);
        registrationPage.checkPlaceholder(RegistrationLocators.FIELD_PHONE_NUMBER, RegistrationData.FIELD_PLACEHOLDER_PHONE_NUMBER);
        registrationPage.checkValue(RegistrationLocators.FIELD_PHONE_NUMBER, RegistrationData.FIELD_VALUE_PHONE_NUMBER);
    }

    @Test
    @DisplayName("Проверка отображения и корректности текста неактивной кнопки")
    public void testContinueButtonIsInactive() {
        registrationPage.shouldBeVisible(RegistrationLocators.BUTTON_CONTINUE);
        registrationPage.checkTextIsCorrect(RegistrationLocators.BUTTON_CONTINUE, RegistrationData.BUTTON_REGISTRATION_PAGE_CONTINUE);
        registrationPage.checkButtonIsDisabled(RegistrationLocators.BUTTON_CONTINUE);
    }

    @Test
    @DisplayName("Проверка отображения введенного номера телефона")
    public void testDisplayPhoneNumber() {
        registrationPage.valueInput(RegistrationLocators.FIELD_PHONE_NUMBER, TestConfig.getPhoneNumber());
        registrationPage.checkValue(RegistrationLocators.FIELD_PHONE_NUMBER, RegistrationData.FIELD_VALUE_PHONE_NUMBER + TestConfig.getPhoneNumber());
    }

    @Test
    @DisplayName("Проверка отображения и корректности текста активной кнопки")
    public void testContinueButtonActive() {
        registrationPage.valueInput(RegistrationLocators.FIELD_PHONE_NUMBER, TestConfig.getPhoneNumber());
        registrationPage.shouldBeVisible(RegistrationLocators.BUTTON_CONTINUE);
        registrationPage.checkTextIsCorrect(RegistrationLocators.BUTTON_CONTINUE, RegistrationData.BUTTON_REGISTRATION_PAGE_CONTINUE);
        registrationPage.checkButtonIsEnabled(RegistrationLocators.BUTTON_CONTINUE);
    }

    @Test
    @DisplayName("Успешный ввод номера телефона")
    public void testSuccessfulPhoneNumberInput() {
        registrationPage.valueInput(RegistrationLocators.FIELD_PHONE_NUMBER, TestConfig.getPhoneNumber());
        registrationPage.buttonClick(RegistrationLocators.BUTTON_CONTINUE);
        registrationPage.shouldBeVisible(RegistrationLocators.TITLE_INPUT_CODE);
    }

    @Test
    @DisplayName("Проверка ввода букв в поле ввода номера телефона")
    public void testLetterPhoneNumber() {
        registrationPage.valueInput(RegistrationLocators.FIELD_PHONE_NUMBER, RegistrationData.INVALID_PHONE_NUMBER_LETTER);
        registrationPage.checkValue(RegistrationLocators.FIELD_PHONE_NUMBER, RegistrationData.FIELD_VALUE_PHONE_NUMBER);
        registrationPage.checkButtonIsDisabled(RegistrationLocators.BUTTON_CONTINUE);
    }

    @Test
    @DisplayName("Проверка ввода букв кириллицы в поле ввода номера телефона")
    public void testCyrillicPhoneNumber() {
        registrationPage.valueInput(RegistrationLocators.FIELD_PHONE_NUMBER, RegistrationData.INVALID_PHONE_NUMBER_CYRILLIC);
        registrationPage.checkValue(RegistrationLocators.FIELD_PHONE_NUMBER, RegistrationData.FIELD_VALUE_PHONE_NUMBER);
        registrationPage.checkButtonIsDisabled(RegistrationLocators.BUTTON_CONTINUE);
    }

    @Test
    @DisplayName("Проверка ввода невалидного короткого номера в поле ввода номера телефона")
    public void testShortPhoneNumber() {
        registrationPage.valueInput(RegistrationLocators.FIELD_PHONE_NUMBER, RegistrationData.INVALID_PHONE_NUMBER_SHORT);
        registrationPage.checkValue(RegistrationLocators.FIELD_PHONE_NUMBER, RegistrationData.FIELD_VALUE_PHONE_NUMBER + RegistrationData.INVALID_PHONE_NUMBER_SHORT);
        registrationPage.checkButtonIsDisabled(RegistrationLocators.BUTTON_CONTINUE);
    }

    @Test
    @DisplayName("Проверка ввода невалидного длинного номера в поле ввода номера телефона")
    public void testLongPhoneNumber() {
        registrationPage.valueInput(RegistrationLocators.FIELD_PHONE_NUMBER, RegistrationData.INVALID_PHONE_NUMBER_LONG);
        registrationPage.checkValue(RegistrationLocators.FIELD_PHONE_NUMBER, RegistrationData.FIELD_VALUE_PLUS + RegistrationData.INVALID_PHONE_NUMBER_LONG);
        registrationPage.checkButtonIsDisabled(RegistrationLocators.BUTTON_CONTINUE);
    }
}
