package runners;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;


@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/java/features", // Path to feature files
    glue = {"stepDefinitions"},               // Package containing step definitions
    //tags = "@AddPlace",
   // plugin = {"pretty", "html:target/cucumber-reports.html"}, // Reporting
    plugin= "json:target/jsonReports/cucumber-report.json",
    monochrome = true                         // Better console output
)
public class TestNGRunners {
}


// this command is not working -> mvn test -Dcucumber.options="--tags @AddPlace"

// below command is working
// mvn test -Dcucumber.filter.tags="@AddPlace"

// maven cucumber reporting plugin