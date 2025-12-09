package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class FileUpload extends BasePage {
    By uploadFile = By.xpath("//input[@id='browse']");

    public void uploadFile(String path) {
        driver.findElement(uploadFile).sendKeys(path);
    }

    public void uploadFileHomeTask(String path1, String path2) {
        driver.findElement(uploadFile).sendKeys(path1, "\n", path2);
    }

    public FileUpload (WebDriver driver, Actions actions) {
        super(driver, actions);
    }
}
