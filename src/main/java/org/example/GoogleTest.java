package org.example;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.qameta.allure.Epic;
import jdk.jfr.Description;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;


import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;


public class GoogleTest {

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 10000;
    }

    @Test
    @Description("Проверка поиска и навигации в Wikipedia")
    @Epic("AutoTest")
    public void wikipediaSearchTest() {
        String expectedText = "История";
        Selenide.open("https://www.wikipedia.org/");

        $x("//*[@id='searchInput']").shouldBe(visible).setValue("Gomelavia").pressEnter();
        ElementsCollection searchList = $$x("//a[@href='#История']");
        searchList.findBy(text(expectedText)).shouldBe(visible).click();
        System.out.println("Search performed");
    }
}




