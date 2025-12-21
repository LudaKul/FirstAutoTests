package org.example.test;

import io.qameta.allure.Epic;
import jdk.jfr.Description;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;


public class TextInputTest extends BaseTest {

    Logger loggerAlert = LogManager.getLogger(TextInputTest.class);

    @Test
    @Description("Проверка изменения текста кнопки после ввода")
    @Epic("AutoTest")

    public void inputTest() {
        homePage.redirectToSection("Text Input");

        final String inputTextFirstTime = "Подмигни, если тебе нужен оффер";
        loggerAlert.error("test words is {}", inputTextFirstTime);
        textInput.inputTextInField(inputTextFirstTime);
        textInput.clickInputButton();

        String actualText = textInput.getButtonText();
        Assert.assertEquals(actualText, inputTextFirstTime);

        textInput.clearInputField();

        final String inputTextSecondTime = ";)";
        textInput.inputTextInField(inputTextSecondTime);
        textInput.clickInputButton();

        String actualText2 = textInput.getButtonText();
        Assert.assertEquals(actualText2, inputTextSecondTime);
    }
}
