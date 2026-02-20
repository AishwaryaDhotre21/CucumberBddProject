package org.shopcart.demo.com.appHooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.shopcart.demo.com.base.DriverFactory;

public class Hooks {
    @Before
    public void setUp() {
        // Always create a fresh driver per scenario
        DriverFactory.getDriver();
    }

    @After
    public void tearDown() {
        // Quit ONLY here
        DriverFactory.quitDriver();
    }

    // Add a JVM shutdown hook to flush the ExtentReports once all tests complete
    static {
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            try {
                ExtentManager.getExtent().flush();
            } catch (Exception e) {
                // ignore
            }
        }));
    }
}
