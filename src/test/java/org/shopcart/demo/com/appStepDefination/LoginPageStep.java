package org.shopcart.demo.com.appStepDefination;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.shopcart.demo.com.appPages.HomePage;
import org.shopcart.demo.com.appPages.LoginPage;
import org.shopcart.demo.com.base.DriverFactory;

public class LoginPageStep {
    //private static WebDriver driver;
/*    WebDriver driver;
    HomePage homePage;
    LoginPage loginPage;*/

    private WebDriver driver() {
        return DriverFactory.getDriver();
    }

    private LoginPage loginPage() {
        return new LoginPage(driver());
    }
    private HomePage homePage()
    {
        return new HomePage(driver());
    }
    @Given("user is on the landing page of shopping cart app")
    public void user_is_on_the_landing_page_of_shopping_cart_app() {
        System.out.println("Entering the testing step");
      System.out.println("User is on the landing page of shopping cart app");
    /*  driver= DriverFactory.getDriver();
      driver.get("https://automationexercise.com/");
      loginPage=new LoginPage(driver);
        homePage=new HomePage(driver);*/
        driver().get("https://automationexercise.com/");
    /*  driver=new ChromeDriver();
      driver.get("https://automationexercise.com/");*/
    }

    @When("user clicks the login button")
    public void user_clicks_the_login_button() {
       System.out.println("User clicks the login button");
         homePage().clickLoginLink();
     /*  driver.findElement(By.xpath("//a[contains(@href,'login')]")).click();*/
    }

    @When("user enters the email {string}")
    public void user_enters_the_email(String email) {
      System.out.println("User enters the email: " + email);
     // driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys(email);
        loginPage().enterUsername(email);
    }

    @When("user enters the password {string}")
    public void user_enters_the_password(String password) {
       System.out.println("User enters the password: " + password);
       //driver.findElement(By.xpath("//input[@data-qa='login-password']")).sendKeys(password);
        loginPage().enterPassword(password);
    }

    @When("user clicks on login button")
    public void user_clicks_on_login_button() {
       System.out.println("User clicks on login button");
       //driver.findElement(By.xpath("//button[text()='Login']")).click();
        loginPage().clickLogin();
    }

    @Then("user navigated to home page of shopping cart app")
    public void user_navigated_to_home_page_of_shopping_cart_app() {
        System.out.println("User navigated to home page of shopping cart app");
        System.out.println("Exit !!!");
    }
    @Then("user should see an error message {string}")
    public void user_should_see_an_error_message(String msg) {
      //  Assert.assertTrue(driver.findElement(By.xpath("//p[contains(text(),'incorrect')]")).getText().equals(msg));
        Assert.assertTrue(msg.equals(loginPage().getErrorMessage()));
    }

}
