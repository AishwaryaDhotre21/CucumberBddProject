package org.shopcart.demo.com.testrunners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = {"src/test/resources/AppFeatures"},
        glue = {"org.shopcart.demo.com.appStepDefination",
                "org.shopcart.demo.com.appHooks"},
        plugin = {"pretty","html:target/CucumberReports/report.html"},
        monochrome = true,
        dryRun = false
)
public class MyTestRunnerWithJunit {

}
