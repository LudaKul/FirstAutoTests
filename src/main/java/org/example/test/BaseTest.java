package org.example.test;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import io.github.bonigarcia.wdm.WebDriverManager;
import io.qameta.allure.Allure;
import org.example.pages.*;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Properties;


import static com.codeborne.selenide.WebDriverRunner.getWebDriver;

public abstract class BaseTest {

    static String browser = System.getProperty("browserType", "chrome");

    protected Properties runProperties;
    protected HomePage homePage = new HomePage();
    protected MouseOverPage mouseOverPage = new MouseOverPage();
    protected AlertsPage alertsPage = new AlertsPage();
    protected TextInput textInput = new TextInput();
    protected FileUpload fileUpload = new FileUpload();
    protected DynamicTablePage dynamicTablePage = new DynamicTablePage();
    protected AjaxPage ajaxPage = new AjaxPage();
    protected SampleAppPage sampleAppPage = new SampleAppPage();
    protected HiddenLayers hiddenLayers = new HiddenLayers();

    @BeforeSuite
    public void setUpSelenide() {
        setupWebDriverManager();
        Configuration.browser = browser;
        Configuration.browserSize = "1920x1080";

    }

    private void setupWebDriverManager() {
        switch (browser.toLowerCase()) {
            case "edge":
                WebDriverManager.edgedriver().setup();
                break;
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                break;
            case "chrome":
            default:
                WebDriverManager.chromedriver().setup();
                break;
        }
    }

    @BeforeSuite
    public void setProperties() throws IOException {
        runProperties = new Properties();
        FileInputStream fis = new FileInputStream("src/main/resources/properties.properties");
        runProperties.load(fis);
        fis.close();
    }

    @BeforeClass
    public void openBasePage() {
        try {
            setProperties();
        } catch (IOException e) {
            e.printStackTrace();
        }
        Selenide.open(runProperties.getProperty("baseUrl"));
    }

    public void closeCurrentTab() {
        Selenide.closeWindow();
    }

    public static void getScreenshot() {
        byte[] bytes = Selenide.screenshot(OutputType.BYTES);
        if (bytes != null) {
            Allure.addAttachment("Screen", "image/png", new ByteArrayInputStream(bytes), ".png");
        } else {
            System.out.println("не удалось сделать скрин");
        }

    }
    public void switchToLastOpenTab() {
        WebDriver driver = getWebDriver();
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(tabs.size() - 1));
    }
}





