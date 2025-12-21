package org.example.test;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.WebDriverRunner;
import io.qameta.allure.Epic;
import jdk.jfr.Description;
import org.openqa.selenium.WindowType;
import org.testng.annotations.Test;

import java.util.Set;


public class MultipleWindowsTest extends BaseTest {
    @Test
    @Description("Работа с несколькими вкладками браузера")
    @Epic("AutoTest")

    public void multipleWindows() {
        Selenide.open(runProperties.getProperty("baseUrl"));
        String playGraundHandle = WebDriverRunner.getWebDriver().getWindowHandle();

        Selenide.switchTo().newWindow(WindowType.TAB);

        Selenide.open("https://www.google.com");

        String googleHandle = WebDriverRunner.getWebDriver().getWindowHandle();
        Set<String> browserTabs = WebDriverRunner.getWebDriver().getWindowHandles();
        Selenide.switchTo().window(playGraundHandle);
        homePage.redirectToSection("File Upload");
        Selenide.closeWindow();

    }
}
