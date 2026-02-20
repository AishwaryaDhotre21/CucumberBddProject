package org.shopcart.demo.com.appPages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.shopcart.demo.com.base.DriverFactory;

public class LoginPage {
    WebDriver driver;

    By userLoginEmail= By.xpath("//input[@data-qa='login-email']");
    By userLoginPassword= By.xpath("//input[@data-qa='login-password']");
    By loginButton= By.xpath("//button[text()='Login']");
    By loginErrorMessage=By.xpath("//p[contains(text(),'incorrect')]");
    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterUsername(String user) {
        driver.findElement(userLoginEmail).sendKeys(user);
    }

    public void enterPassword(String pass) {
        driver.findElement(userLoginPassword).sendKeys(pass);
    }
    public String getErrorMessage() {
       DriverFactory.getDriverWait().until(ExpectedConditions.visibilityOfElementLocated(loginErrorMessage));
       String str= driver.findElement(loginErrorMessage).getText();
       return str;
    }
    public void clickLogin() {
        driver.findElement(loginButton).click();
    }
}
