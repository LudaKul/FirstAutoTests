package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;


//HomeWork
public class TextInput extends BasePage {
    By inputField = By.xpath("//input[@id='newButtonName']");
    By inputButton = By.xpath("//button[@id='updatingButton']");

    public TextInput(WebDriver driver, Actions actions) {
        super(driver, actions);
    }

    public void inputTextInField(String text) {
        driver.findElement(inputField).sendKeys(text);
    }

    public void clickInputButton() {
        driver.findElement(inputButton).click();
    }

    public String getButtonText() {
        return driver.findElement(inputButton).getText();
    }

    public void clearInputField() {
        driver.findElement(inputField).clear();
    }
}
