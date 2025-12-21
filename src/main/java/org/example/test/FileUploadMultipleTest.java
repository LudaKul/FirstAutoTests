package org.example.test;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import io.qameta.allure.Epic;
import jdk.jfr.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static com.codeborne.selenide.Selenide.$$x;

public class FileUploadMultipleTest extends BaseTest {
    @Test
    @Description("Загрузка нескольких файлов и проверка их отображения")
    @Epic("AutoTest")

    public void uploadHomeTask() throws InterruptedException {
        homePage.redirectToSection("File Upload");

        Selenide.switchTo().frame(0);
        File fileFirst = new File("src/main/resources/HomeTask.txt");
        File fileSecond = new File("src/main/resources/NewFile.txt");
        fileUpload.uploadFileHomeTask(fileFirst.getAbsolutePath(), fileSecond.getAbsolutePath());

        List<String> expectedNamesFiles = Arrays.asList("HomeTask.txt", "NewFile.txt");

        ElementsCollection downloadedFiles = $$x("//div[@class='file-info']/p");

        List<String> actualNameFiles = downloadedFiles.texts();

        Assert.assertTrue(actualNameFiles.containsAll(expectedNamesFiles));
        System.out.println("Ожидаемые: " + expectedNamesFiles);
        System.out.println("Фактические: " + actualNameFiles);

    }

}
