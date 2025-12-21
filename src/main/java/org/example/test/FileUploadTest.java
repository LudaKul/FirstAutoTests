package org.example.test;

import com.codeborne.selenide.Selenide;
import io.qameta.allure.Epic;
import jdk.jfr.Description;
import org.testng.annotations.Test;

import java.io.File;

public class FileUploadTest extends BaseTest {

    @Test
    @Description("Проверка загрузки одного файла")
    @Epic("AutoTest")

    public void uploadTest() throws InterruptedException{
        homePage.redirectToSection("File Upload");

       Selenide.switchTo().frame(0);
        File file = new File("src/main/resources/FileToUpload.txt");
        fileUpload.uploadFile(file);
    System.out.println("uploaded");
    }
    }