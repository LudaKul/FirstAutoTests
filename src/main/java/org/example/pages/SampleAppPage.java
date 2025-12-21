package org.example.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.testng.annotations.Test;

import static com.codeborne.selenide.Selenide.$x;

public class SampleAppPage extends BasePage {

    protected SelenideElement userNameField = $x("//input[@placeholder='User Name']");
    protected SelenideElement passwordField = $x("//input[@type='password']");
    protected SelenideElement logInButton = $x("//button[@id='login']");
    protected SelenideElement errorMessage = $x("//label[text()='Invalid username/password']");
    protected SelenideElement successMessage = $x("//label[@class='text-success']");

    @Step("Нажать кнопку Log In")
    public void clickLogInButton() {
        logInButton.click();
    }

    @Step("Ввести текст в поле User Name")
    public void inputTextInUserName(String text) {
        userNameField.sendKeys(text);
    }

    @Step("Ввести текст в поле Password")
    public void inputTextInPasswordField(String text) {
        passwordField.sendKeys(text);
    }
    @Step("Очистить поле User Name")
    public void clearUserNameField() {
        userNameField.clear();
    }
    @Step("Очистить поле Password")
    public void clearPasswordField() {
        passwordField.clear();
    }

    @Step("Получить ошибку")
    public SelenideElement getErrorMessage() {
        return errorMessage;
    }

    @Step("Получить сообщение об успехе")
    public SelenideElement getSuccessMessage() {
        return successMessage;
    }
}
