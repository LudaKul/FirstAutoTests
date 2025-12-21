package org.example.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.$x;

public class MouseOverPage extends BasePage {

    protected SelenideElement clickMeButton = $x("//div/a[text() ='Click me']");
    protected SelenideElement clickMeButtonCounter = $x("//span[@id='clickCount']");

    @Step("Навести курсор на click me button ")
    public void hoverClickMeButton() {
        clickMeButton.hover();
    }

    @Step("Получить счетчик кликов")
    public String getClickCounter() {
        return clickMeButtonCounter.getText();
    }

    @Step("Сделать двойной клик")
    public void doubleClick(int clickCount) {
        for (int i = 0; i < clickCount; i++) {
            clickMeButton.doubleClick();
        }
    }

    @Step("Получить атрибут Click Me")
    public String getClickMeAttribute(String attributeName) {
        return clickMeButton.getAttribute(attributeName);
    }

}
