package org.example.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;


import static com.codeborne.selenide.Selenide.$x;


//HomeWork
public class TextInput extends BasePage {
    protected SelenideElement inputField = $x("//input[@id='newButtonName']");
    protected SelenideElement inputButton = $x("//button[@id='updatingButton']");


    @Step("Ввести текст в поле ")
    public void inputTextInField(String text) {
        inputField.sendKeys(text);
    }
    @Step("Нажать кнопку Input")
    public void clickInputButton() {
        inputButton.click();
    }
    @Step("Получить текст с кнопки")
    public String getButtonText() {
        return inputButton.getText();
    }

    @Step("Очистить поле ввода")
    public void clearInputField() {
       inputField.clear();
    }
}
