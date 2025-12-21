package org.example.test;

import io.qameta.allure.Epic;
import jdk.jfr.Description;
import org.testng.Assert;
import org.testng.annotations.Test;

import static com.codeborne.selenide.Condition.*;

public class SampleAppPageTest extends BaseTest {

    @Test(priority = 1)
    @Description("Негативный сценарий: вход с пустыми полями")
    @Epic("AutoTest")

    public void logInWithEmptyField() {
        homePage.redirectToSection("Sample App");
        sampleAppPage.clickLogInButton();
        sampleAppPage.getErrorMessage().shouldBe(visible);
    }

    @Test(priority = 2)
    @Description("Негативный сценарий: вход с одним заполненным полем")
    @Epic("AutoTest")

    public void logInWithOnlyUserName() {
        final String inputUserName = "Lyudmila";
        sampleAppPage.inputTextInUserName(inputUserName);
        sampleAppPage.clickLogInButton();
        sampleAppPage.getErrorMessage().shouldBe(visible);
        sampleAppPage.clearUserNameField();
    }

    @Test(priority = 3)
    @Description("Позитивный сценарий: вход по валидным параметрам")
    @Epic("AutoTest")

    public void logInWithValidParams() {
        final String inputUserName1 = "Lyudmila";
        final String inputPassword = "pwd";
        sampleAppPage.inputTextInUserName(inputUserName1);
        sampleAppPage.inputTextInPasswordField(inputPassword);
        sampleAppPage.clickLogInButton();
        sampleAppPage.getSuccessMessage().shouldBe(visible);
    }

    @Test(priority = 4)
    @Description("Проверка сообщения об успешном логине: текст и цвет")
    @Epic("AutoTest")

    public void getAttributeSuccessMessage() {
        final String expectedTextMessage = "Welcome, Lyudmila!";
        System.out.println("Ожидаемый текст: " + expectedTextMessage);
        final String expectedColorMessage = "rgba(40, 167, 69, 1)";
        System.out.println("Ожидаемый цвет: " + expectedColorMessage);
        String actualText = sampleAppPage.getSuccessMessage().getText();
        System.out.println("Фактический текст: " + actualText);
        String actualColor = sampleAppPage.getSuccessMessage().getCssValue("color");
        System.out.println("Фактический цвет: " + actualColor);
        Assert.assertEquals(expectedTextMessage, actualText);
        Assert.assertEquals(actualColor, expectedColorMessage);
    }
}
