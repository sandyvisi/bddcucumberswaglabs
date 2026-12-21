package utils;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import static utils.DriverManager.getDriver;


public class TestPageHandler {

    public void enterValue(By locator,String value)
    {
       WebElement textField =  getDriver().findElement(locator);
        textField.sendKeys(value);
    }

    public void click(By locator)
    {
        WebElement btn = getDriver().findElement(locator);
        btn.click();
    }

    public String getTitleOfPage()
    {
       return getDriver().getTitle();
    }

}
