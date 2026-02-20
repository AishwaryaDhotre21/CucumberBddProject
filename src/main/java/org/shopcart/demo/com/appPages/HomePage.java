package org.shopcart.demo.com.appPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;

public class HomePage {
    WebDriver driver;
    private By loginLink= By.xpath("//a[contains(@href,'login')]");

    // Constructor
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickLoginLink() {
        driver.findElement(loginLink).click();
    }
}
