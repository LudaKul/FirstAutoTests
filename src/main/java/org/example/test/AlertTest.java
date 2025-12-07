package org.example.test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDate;

public class AlertTest extends BaseTest {


    //    ClassWork
    @Test
    public void touchAlerts() throws InterruptedException {
        homePage.redirectToSection("Alerts");
        alertsPage.clickPromptButton();


        final String inputText = "TestAlert";
        String expectedText = "User value: %s".formatted(inputText);

        alertsPage.setTextAlert(inputText);
        alertsPage.confirmAlert();

        WebDriverWait wait = new WebDriverWait(getWebDriver(), Duration.ofSeconds(16));
        wait.until(ExpectedConditions.alertIsPresent());

        String actualText = alertsPage.getTextFromAlert();
        alertsPage.confirmAlert();
        Assert.assertEquals(actualText, expectedText);
    }

//    HomeWork

    @Test
    public void touchAlertsConfirm() throws InterruptedException {
        homePage.redirectToSection("Alerts");
        alertsPage.clickConfirmButton();

        DayOfWeek today = LocalDate.now().getDayOfWeek();
        System.out.println("Today is " + today);
        if (today == DayOfWeek.FRIDAY) {
            alertsPage.confirmAlert();
            System.out.println("Was done confirm");
        } else {
            alertsPage.dismissAlert();
            System.out.println("Was done dismiss");
        }
        WebDriverWait wait = new WebDriverWait(getWebDriver(), Duration.ofSeconds(16));
        wait.until(ExpectedConditions.alertIsPresent());
        alertsPage.confirmAlert();
    }
}



