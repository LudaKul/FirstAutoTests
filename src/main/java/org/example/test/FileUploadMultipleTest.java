package org.example.test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FileUploadMultipleTest extends BaseTest {
    @Test
    public void uploadHomeTask() throws InterruptedException {
        homePage.redirectToSection("File Upload");

        getWebDriver().switchTo().frame(0);
        File fileFirst = new File("src/main/resources/HomeTask.txt");
        File fileSecond = new File("src/main/resources/NewFile.txt");
        fileUpload.uploadFileHomeTask(fileFirst.getAbsolutePath(), fileSecond.getAbsolutePath());

        List<String> expectedNamesFiles = Arrays.asList("HomeTask.txt", "NewFile.txt");

        List<WebElement> downloadedFiles = getWebDriver().findElements(
                By.xpath("//div[@class='file-info']/p"));

        List<String> actualNameFiles = new ArrayList<>();
        for (WebElement element : downloadedFiles) {
            String fileName = element.getText().trim();
            actualNameFiles.add(fileName);
        }

        Assert.assertTrue(actualNameFiles.containsAll(expectedNamesFiles));
        System.out.println("Ожидаемые: " + expectedNamesFiles);
        System.out.println("Фактические: " + actualNameFiles);

    }

}
