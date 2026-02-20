package org.shopcart.demo.com.appHooks;

import com.aventstack.extentreports.ExtentTest;
import io.cucumber.plugin.ConcurrentEventListener;
import io.cucumber.plugin.event.EventHandler;
import io.cucumber.plugin.event.EventPublisher;
import io.cucumber.plugin.event.TestCaseFinished;
import io.cucumber.plugin.event.TestCaseStarted;
import io.cucumber.plugin.event.TestStepFinished;
import io.cucumber.plugin.event.TestStepStarted;
import io.cucumber.plugin.event.PickleStepTestStep;
import io.cucumber.plugin.event.Result;
import io.cucumber.plugin.event.Status;
import org.shopcart.demo.com.base.DriverFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.util.Optional;

/**
 * Cucumber concurrent event listener that maps Cucumber events to ExtentReports.
 * Uses ThreadLocal ExtentTest so it is safe for parallel execution.
 */
public class CucumberExtentReporter implements ConcurrentEventListener {

    private final EventHandler<TestCaseStarted> caseStartedHandler = event -> {
        String name = event.getTestCase().getName();
        ExtentTest test = ExtentTestManager.createTest(name);
        test.info("TestCase started: " + name);
    };

    private final EventHandler<TestStepStarted> stepStartedHandler = event -> {
        Optional<PickleStepTestStep> step = getPickle(event);
        step.ifPresent(s -> ExtentTestManager.getTest().info("Step: " + s.getStep().getText()));
    };

    private final EventHandler<TestStepFinished> stepFinishedHandler = event -> {
        Result result = event.getResult();
        ExtentTest test = ExtentTestManager.getTest();
        Optional<PickleStepTestStep> step = getPickle(event);
        String stepText = step.map(s -> s.getStep().getText()).orElse("[hook]");
        if (result.getStatus() == Status.PASSED) {
            test.pass("Step passed: " + stepText);
        } else if (result.getStatus() == Status.FAILED) {
            test.fail("Step failed: " + stepText + " - " + result.getError());
            attachScreenshot();
        } else {
            test.warning("Step status: " + result.getStatus() + " - " + stepText);
        }
    };

    private final EventHandler<TestCaseFinished> caseFinishedHandler = event -> {
        Result result = event.getResult();
        ExtentTest test = ExtentTestManager.getTest();
        if (result.getStatus() == Status.PASSED) {
            test.pass("TestCase finished: " + event.getTestCase().getName());
        } else if (result.getStatus() == Status.FAILED) {
            test.fail("TestCase failed: " + event.getTestCase().getName() + " - " + result.getError());
        } else {
            test.info("TestCase finished with status: " + result.getStatus());
        }
        // remove the test after finishing
        ExtentTestManager.removeTest();
        // flush to ensure report is updated when running in parallel
        ExtentManager.getExtent().flush();
    };

    @Override
    public void setEventPublisher(EventPublisher publisher) {
        publisher.registerHandlerFor(TestCaseStarted.class, caseStartedHandler);
        publisher.registerHandlerFor(TestStepStarted.class, stepStartedHandler);
        publisher.registerHandlerFor(TestStepFinished.class, stepFinishedHandler);
        publisher.registerHandlerFor(TestCaseFinished.class, caseFinishedHandler);
    }

    private Optional<PickleStepTestStep> getPickle(io.cucumber.plugin.event.Event event) {
        if (event instanceof TestStepStarted) {
            io.cucumber.plugin.event.TestStepStarted ts = (TestStepStarted) event;
            if (ts.getTestStep() instanceof PickleStepTestStep) {
                return Optional.of((PickleStepTestStep) ts.getTestStep());
            }
        } else if (event instanceof TestStepFinished) {
            io.cucumber.plugin.event.TestStepFinished ts = (TestStepFinished) event;
            if (ts.getTestStep() instanceof PickleStepTestStep) {
                return Optional.of((PickleStepTestStep) ts.getTestStep());
            }
        }
        return Optional.empty();
    }

    private void attachScreenshot() {
        try {
            WebDriver driver = DriverFactory.getDriver();
            if (driver instanceof TakesScreenshot) {
                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                ExtentTestManager.getTest().addScreenCaptureFromBase64String(java.util.Base64.getEncoder().encodeToString(screenshot));
            }
        } catch (Exception e) {
            ExtentTestManager.getTest().warning("Failed to capture screenshot: " + e.getMessage());
        }
    }
}
