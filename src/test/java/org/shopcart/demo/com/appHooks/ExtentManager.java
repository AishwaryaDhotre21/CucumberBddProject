package org.shopcart.demo.com.appHooks;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Thread-safe singleton manager for ExtentReports instance.
 */
public final class ExtentManager {
    private ExtentManager() {
        // prevent instantiation
    }

    private static ExtentReports extent;

    public synchronized static ExtentReports getExtent() {
        if (extent == null) {
            extent = new ExtentReports();

            try {
                Path outDir = Paths.get(System.getProperty("user.dir"), "target", "CucumberReports");
                Files.createDirectories(outDir);
                String reportPath = outDir.resolve("extent-report.html").toString();

                ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
                spark.config().setDocumentTitle("Automation Test Report");
                spark.config().setReportName("Cucumber Test Results");
                spark.config().setTheme(Theme.STANDARD);

                extent.attachReporter(spark);
            } catch (Exception e) {
                throw new RuntimeException("Failed to create Extent report directory", e);
            }
        }
        return extent;
    }
}
