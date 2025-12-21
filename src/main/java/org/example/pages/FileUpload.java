package org.example.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import java.io.File;

import static com.codeborne.selenide.Selenide.$x;

public class FileUpload extends BasePage {
    protected   SelenideElement uploadFileInput = $x("//input[@id='browse']");

    @Step("Загрузить файл")
    public void uploadFile(File file) {
       uploadFileInput.sendKeys(file.getAbsolutePath());
    }
    @Step("Загрузить домашний файл")
    public void uploadFileHomeTask(String path1, String path2) {
        uploadFileInput.sendKeys(path1 + "\n" + path2);
    }


}