package org.example.test;

import org.example.pages.TextInput;
import org.testng.Assert;
import org.testng.annotations.Test;

//HomeWork
public class TextInputTest extends BaseTest {

    @Test
    public void inputTest(){
        homePage.redirectToSection("Text Input");

        final String inputTextFirstTime = "Подмигни, если тебе нужен оффер";
        textInput.inputTextInField(inputTextFirstTime);
        textInput.clickInputButton();

        String actualText = textInput.getButtonText();
        Assert.assertEquals(actualText, inputTextFirstTime);

        textInput.clearInputField();

        final String inputTextSecondTime = ";)";
        textInput.inputTextInField(inputTextSecondTime);
        textInput.clickInputButton();

        String actualText2 = textInput.getButtonText();
        Assert.assertEquals(actualText2, inputTextSecondTime);

    }
}
