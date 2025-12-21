package org.example.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class HiddenLayers extends BasePage{

    protected SelenideElement greenButton =$x("//button[@id='greenButton']");
    public SelenideElement blueButton =$x("//button[@id='blueButton']");

    @Step("Нажать зеленую кнопку")
    public void clickGreenButton() {
        greenButton.click();
    }

    @Step("Проверить синюю кнопку")
    public void checkBlueButtonIsVisible() {
        blueButton.shouldBe(visible);
    }


}
