package org.example.test;


import io.qameta.allure.Epic;
import jdk.jfr.Description;
import org.testng.Assert;
import org.testng.annotations.Test;
import static com.codeborne.selenide.Condition.visible;


public class HiddenLayersTest extends BaseTest {

    @Test
    @Description("Проверка, что второй клик по зелёной кнопке невозможен\"")
    @Epic("AutoTest")

    public void clickGreenButton() {
        homePage.redirectToSection("Hidden Layers");
        hiddenLayers.clickGreenButton();
        hiddenLayers.blueButton.shouldBe(visible);
        try {
            hiddenLayers.clickGreenButton();
            Assert.fail("Второй клик по зелёной кнопке должен быть невозможен!");
        } catch (Throwable e) {
            String errorMessage = e.toString();
            Assert.assertTrue(
                    errorMessage.contains("not clickable") ||
                            errorMessage.contains("ElementClickInterceptedException"),
                    "Ожидалась ошибка 'not clickable', но получено: " + errorMessage
            );
            System.out.println("ТЕСТ ПРОЙДЕН! Второй клик невозможен.");
            System.out.println("   Причина: " +
                    e.getMessage().replace("Caused by: ", "").split("\n")[0]);
        }
    }
}