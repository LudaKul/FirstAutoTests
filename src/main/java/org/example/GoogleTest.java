package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;


public class GoogleTest {
    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public WebDriver prepare() {
        System.setProperty("webdriver.chrome.driver", "/home/user/Documents/chromedriver-linux64/chromedriver");
        driver = new ChromeDriver();
        driver.manage().window().fullscreen();
        wait = new WebDriverWait(driver, Duration.ofSeconds(25));
        return driver;
    }

    @AfterMethod
    public void shutDown() {
        driver.quit();
    }

    @Test
    public void googleSearchTest() {
        String expectedHeader = "New Cars, Used Cars, Car Dealers, Prices & Reviews";
        driver.get("https://www.google.com/");

        By searchFieldLoc = By.xpath("//textarea[@id='APjFqb']");
        WebElement searchField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(searchFieldLoc)
        );
        searchField.sendKeys("cars", Keys.ENTER);

        System.out.println("..");


        By resultSet = By.xpath("//a/h3");
        List<WebElement> searchList = driver.findElements(resultSet);
        WebElement target = searchList.stream().filter(el -> el.getText().contains(expectedHeader)).findAny().orElseThrow(() -> new RuntimeException("Header not found: " + expectedHeader));
        ;
        Assert.assertEquals(target.getText(), expectedHeader);
        target.findElement(By.xpath("./..")).click();

        System.out.println("..");
    }
//    @Test
//    public void wikipediaSearchTest(){
//        String expectedText = "#История";
//        driver.get("https://www.wikipedia.org/");
//
//        By searchInputField = By.xpath("//*[@id='searchInput']");
//        WebElement searchField = wait.until(ExpectedConditions.visibilityOfElementLocated(searchInputField));
//        searchField.sendKeys("Gomelavia", Keys.ENTER);
//        System.out.println("We are inputing request");
//
//        By resultInput = By.xpath("//a[@href='#История']");
//        WebElement resultInputEl = wait.until(ExpectedConditions.visibilityOfElementLocated(resultInput));
//             resultInputEl.click();
//        System.out.println("We are finding info");


    }




