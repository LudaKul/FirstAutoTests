package org.example.test;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.example.pages.AlertsPage;
import org.example.pages.HomePage;
import org.example.pages.MouseOverPage;
import org.example.pages.TextInput;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;



public abstract class BaseTest {

    protected Properties runProperties;
    protected HomePage homePage = new HomePage(getWebDriver(),getActions());
    protected MouseOverPage mouseOverPage = new MouseOverPage(getWebDriver(),getActions());
    protected AlertsPage alertsPage = new AlertsPage(getWebDriver(), getActions());
    protected TextInput textInput = new TextInput(getWebDriver(), getActions());


   private static WebDriver driver;
    private static Actions actions;

@BeforeClass
    public void openBasePage(){
    driver.get(runProperties.getProperty("baseUrl"));
    }

    @AfterMethod
    public void closeBrowser(){
        driver.close();
    }

    public WebDriver getWebDriver(){
        if(driver == null) {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
            driver.manage().window().fullscreen();
            return driver;
        } else {
            return driver;
        }
    }

    public Actions getActions(){
        if(actions == null) {
            return new Actions(getWebDriver());
        } else {
            return actions;
        }
    }
@BeforeSuite
    public void setProperties() throws IOException {
    runProperties = new Properties();
        FileInputStream fis = new FileInputStream("/home/user/FirstAutoTests/src/main/resources/properties.properties");
        runProperties.load(fis);
        fis.close();

    }
}
