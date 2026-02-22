package runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "stepdefinitions",
        plugin = {
                "pretty",
                "html:target/cucumber-report.html",     // ✅ HTML Report
                "json:target/cucumber.json",            // ✅ JSON Report
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"  // ✅ Allure Report
        }
)
public class RunCucumberTest {
}