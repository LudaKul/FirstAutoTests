package org.example.test;

import org.openqa.selenium.WindowType;
import org.testng.annotations.Test;

import java.util.Set;

public class MultipleWindowsTest extends BaseTest {

    @Test
    public void multipleWindowsTest() {

        String playGraundHandle = getWebDriver().getWindowHandle();
        getWebDriver().switchTo().newWindow(WindowType.TAB);

        getWebDriver().get("https://www.google.com");
        String googleHandle = getWebDriver().getWindowHandle();
        Set<String> browserTabs = getWebDriver().getWindowHandles();
        getWebDriver().switchTo().window(playGraundHandle);
        homePage.redirectToSection("File Upload");

//        getWebDriver().switchTo().window("File Upload"); - by title, not best practice



    }

}
