package org.example.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;


import static com.codeborne.selenide.Selenide.$$x;
import static com.codeborne.selenide.Selenide.$x;

public class DynamicTablePage extends BasePage {

    protected SelenideElement cpuValue = $x("//p[@class='bg-warning']");
    protected ElementsCollection columnHeaders = $$x("//span[@role='columnheader']");
    protected SelenideElement chromeRow = $x("//span[text() ='Chrome']/..");

    @Step("Получить Cpu значение")
    public String getCpuValue() {
        return cpuValue.getText();

    }

    @Step("Получить заголовок")
    public ElementsCollection getHeader() {
        return columnHeaders;
    }

    @Step("Получить строчку Chrome Row")
    public SelenideElement getChromeRow() {
        return chromeRow;
    }
}
