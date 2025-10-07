package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",   // Path to your .feature files
        glue = "steps",                             // Package containing step definitions
        plugin = {
                "pretty",                               // Console output
                "html:target/cucumber-report.html",     // HTML report
                "json:target/cucumber-report.json"      // JSON report
},
        monochrome = true                           // Cleaner console output
)
public class TestRunner extends AbstractTestNGCucumberTests {
    // No additional code needed here
}
