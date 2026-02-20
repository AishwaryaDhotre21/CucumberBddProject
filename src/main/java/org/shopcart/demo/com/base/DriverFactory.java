package org.shopcart.demo.com.base;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import io.github.bonigarcia.wdm.WebDriverManager;

public final class DriverFactory {

    // Prevent instantiation
    private DriverFactory() {
        // Utility class
    }

    // Use ThreadLocal so each test thread gets its own WebDriver instance for parallel runs
    private static final ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();

    public static WebDriver getDriver() {
        if (tlDriver.get() == null) {
            // Ensure driver binary is available
            WebDriverManager.chromedriver().setup();

            ChromeOptions options = new ChromeOptions();
            // You can tune options here if needed (headless, disable-gpu, etc.)
            WebDriver driver = new ChromeDriver(options);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            driver.manage().window().maximize();
            tlDriver.set(driver);
        }
        return tlDriver.get();
    }

    // Always return a WebDriverWait bound to the current thread's driver instance
    public static WebDriverWait getDriverWait() {
        return new WebDriverWait(getDriver(), Duration.ofSeconds(60));
    }

    // Quit only the current thread's driver and remove it from ThreadLocal
    public static void quitDriver() {
        WebDriver driver = tlDriver.get();
        if (driver != null) {
            driver.quit();
            tlDriver.remove();
        }
    }
}
