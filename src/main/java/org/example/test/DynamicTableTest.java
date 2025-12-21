package org.example.test;

import com.codeborne.selenide.ElementsCollection;
import io.qameta.allure.Epic;
import jdk.jfr.Description;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;




public class DynamicTableTest extends BaseTest {
    @Test
    @Description("Проверка значения CPU в динамической таблице")
    @Epic("AutoTest")

    public void tableText(){
        homePage.redirectToSection("Dynamic Table");

        String expectedValue = dynamicTablePage.getCpuValue();

        ElementsCollection actualHeaders = dynamicTablePage.getHeader();


        int cupIndex = 0;
        for(int i = 0; i<actualHeaders.size(); i++){
          String header =  actualHeaders.get(i).getText();
          if (header.equals("CPU")){
              cupIndex = i;
              break;
          }
        }

        String tableValue = dynamicTablePage.getChromeRow()
                .findElements(By.xpath("./span"))
                .get(cupIndex)
                .getText();

        Assert.assertTrue(expectedValue.contains(tableValue));
    }
}
