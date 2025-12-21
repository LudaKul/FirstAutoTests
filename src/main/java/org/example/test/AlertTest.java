package org.example.test;

import com.codeborne.selenide.Selenide;
import io.qameta.allure.Epic;
import jdk.jfr.Description;
import lombok.extern.log4j.Log4j2;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.DayOfWeek;

import java.time.LocalDate;


public class AlertTest extends BaseTest {

Logger loggerAlert = LogManager.getLogger(AlertTest.class);

    @Test
    @Description("Проверка работы Prompt Alert с вводом текста")
    @Epic("AutoTest")

    public void touchAlerts() throws InterruptedException {
        Selenide.open(runProperties.getProperty("baseUrl"));
        homePage.redirectToSection("Alerts");
        alertsPage.clickPromptButton();

        final String inputText = "TestAlert";
        loggerAlert.error("test words is {}", inputText);
        String expectedText = "User value: %s".formatted(inputText);

        alertsPage.setTextAlert(inputText);
        alertsPage.confirmAlert();

        String actualText = alertsPage.getTextFromAlert();
        alertsPage.confirmAlert();
        Assert.assertEquals(actualText, expectedText);
    }


    @Test
    @Description("Подтверждение/отмена Confirm Alert в зависимости от дня недели")
    @Epic("AutoTest")

    public void touchAlertsConfirm() throws InterruptedException {
        Selenide.open(runProperties.getProperty("baseUrl"));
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

        alertsPage.confirmAlert();
    }
}



