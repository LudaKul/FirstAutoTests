package org.example.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Selenide.*;

public class AjaxPage extends BasePage {
    protected SelenideElement triggerButton = $x("//button[@id='ajaxButton']");
    protected SelenideElement spinner = $x("//i[@class='fa fa-spinner fa-spin']");
    protected ElementsCollection dataLoader =  $$x("//div[@id='content']/p[@class='bg-success']");

    @Step("Нажать на кнопку Button Triggering AJAX request ")
    public void startAjaxJob() {
        triggerButton.click();
    }

    @Step("Получить элемент спиннера")
    public SelenideElement getSpinner() {
        return spinner;
    }
    @Step("Получить список загруженных данных")
public ElementsCollection getDataLoader(){
        return dataLoader;
}

}
