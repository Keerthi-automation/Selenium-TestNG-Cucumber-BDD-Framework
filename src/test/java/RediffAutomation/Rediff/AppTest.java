package RediffAutomation.Rediff;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
features = "src/test/resources/features",
glue = "stepdefinitions",
plugin = {"pretty","html:target/cucumber-report.html"},
monochrome = true
)

public class AppTest extends AbstractTestNGCucumberTests {

}
