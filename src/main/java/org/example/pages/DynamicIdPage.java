package org.example.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Selenide.$x;

public class DynamicIdPage extends BasePage{


    @FindBy()
    protected SelenideElement dynamicIdButton = $x("//button[@class='btn btn-primary']");


}

