package org.shopcart.demo.com.testrunners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features=("src/test/resources/AppFeatures"),
        glue={"org.shopcart.demo.com.appStepDefination",
                "org.shopcart.demo.com.appHooks"},
        plugin={"pretty","html:target/CucumberReports/report.html",
                "org.shopcart.demo.com.appHooks.CucumberExtentReporter"}
)
public class MyTestRunnerWithTestNG extends AbstractTestNGCucumberTests {

    // Enable parallel execution of scenarios by providing a parallel DataProvider
    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
