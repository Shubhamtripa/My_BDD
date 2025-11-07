package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = {"./src/test/java/features"},
        glue= {"stepDefinitions","hook"},
        tags = "@Search",
        //1dryRun = true, hello
        plugin= {"html:Reports/CucumberReports.html",
                 "json:Reports/CucumberJSONReports.json",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"}
)
public class CucumberRunnerTest extends AbstractTestNGCucumberTests {

}
