package org.example.test;

import com.codeborne.selenide.Selenide;
import io.qameta.allure.Epic;
import jdk.jfr.Description;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;

public class MouseOverTest extends BaseTest {

    @Test
    @Description("Проверка hover и double click на кнопке")
    @Epic("AutoTest")

    public void mouseTest() throws IOException {
        Selenide.open(runProperties.getProperty("baseUrl"));
        homePage.redirectToSection("Mouse Over");

        String titleBefore = mouseOverPage.getClickMeAttribute("title");
        mouseOverPage.hoverClickMeButton();

        String titleAfter = mouseOverPage.getClickMeAttribute("title");
        Assert.assertNotEquals(titleAfter, titleBefore);
        final int clickCount = 1;
        mouseOverPage.doubleClick(clickCount);
        int actualClickCount = Integer.valueOf(mouseOverPage.getClickCounter());
        Assert.assertTrue(actualClickCount == clickCount * 2);
        System.out.println("tests");

    }
}
