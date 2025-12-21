package org.example.pages;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;


import static com.codeborne.selenide.Selenide.$x;

public class AlertsPage extends BasePage {

    protected SelenideElement promptButton = $x("//button[@id='promptButton']");
    protected SelenideElement confirmButton = $x("//button[@id='confirmButton']");


    @Step("Нажать Подтверждение")
    public void clickPromptButton() {
        promptButton.click();
    }

    @Step("Подтвердить оповещение")
    public void confirmAlert() {
        Selenide.switchTo().alert().accept();
    }

    @Step("Закрыть оповещение")
    public void dismissAlert() {
        Selenide.switchTo().alert().dismiss();
    }

    @Step("Получить текст из оповещения")
    public String getTextFromAlert() {
        return Selenide.switchTo().alert().getText();

    }

    @Step("Установить текст оповещения")
    public void setTextAlert(String text) {
        Selenide.switchTo().alert().sendKeys(text);
    }


    @Step("Нажать Подтвердить")
    public void clickConfirmButton() {
        confirmButton.click();
    }
}
