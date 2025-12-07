package org.example.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.IOException;

public class MouseOverTest extends BaseTest{

    @Test
    public void mouseTest() throws IOException {
        getWebDriver().get(runProperties.getProperty("baseUrl"));
        homePage.redirectToSection("Mouse Over");

        String titleBefore = mouseOverPage.getClickMeAttribute("title");
        mouseOverPage.hoverClickMeButton();
        String titleAfter = mouseOverPage.getClickMeAttribute("title");
        Assert.assertNotEquals(titleAfter,titleBefore);
        final int clickCount = 1;
//        int initialClick = Integer.valueOf(mouseOverPage.getClickCounter());
        mouseOverPage.doubleClick(clickCount);
        int actualClickCount = Integer.valueOf(mouseOverPage.getClickCounter());
        Assert.assertTrue(actualClickCount == clickCount*2);
        System.out.println("tests");

    }
}
