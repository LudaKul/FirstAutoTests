package org.example.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class HomePage extends BasePage {
    protected String LINK_LOCATOR_PATTERN = "//h3/a[text()='%s']";

    @Step("Переход на страницу {sectionName}")

    public void redirectToSection(String sectionName){
        $x(LINK_LOCATOR_PATTERN.formatted(sectionName)).shouldBe(visible, Duration.ofSeconds(10)).click();

    }

}
