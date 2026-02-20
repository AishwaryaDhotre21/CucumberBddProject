package org.shopcart.demo.com.appHooks;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

/**
 * Manages ExtentTest instances per thread to support parallel execution.
 */
public final class ExtentTestManager {
    private ExtentTestManager() {
        // prevent instantiation
    }

    private static final ThreadLocal<ExtentTest> tlTest = new ThreadLocal<>();

    public static ExtentTest getTest() {
        return tlTest.get();
    }

    public static void setTest(ExtentTest test) {
        tlTest.set(test);
    }

    public static void removeTest() {
        tlTest.remove();
    }

    public static ExtentTest createTest(String testName) {
        ExtentReports extent = ExtentManager.getExtent();
        ExtentTest test = extent.createTest(testName);
        setTest(test);
        return test;
    }
}
