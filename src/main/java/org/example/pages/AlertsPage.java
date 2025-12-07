package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class AlertsPage extends BasePage {

   By promptButton = By.xpath("//button[@id='promptButton']");
   By confirmButton = By.xpath("//button[@id='confirmButton']");


//classWork
   public void clickPromptButton() {
       driver.findElement(promptButton).click();
   }

    public void confirmAlert() {
        driver.switchTo().alert().accept();
    }

    public void dismissAlert() {
        driver.switchTo().alert().dismiss();
    }

    public String getTextFromAlert() {
        return driver.switchTo().alert().getText();

    }

    public void setTextAlert(String text) {
        driver.switchTo().alert().sendKeys(text);
    }

    public AlertsPage(WebDriver driver, Actions actions) {
        super(driver, actions);
    }

//    HomeWork

public void clickConfirmButton(){
       driver.findElement(confirmButton).click();
    }


}
