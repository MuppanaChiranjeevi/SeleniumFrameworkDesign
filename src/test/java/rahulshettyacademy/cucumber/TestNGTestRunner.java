package rahulshettyacademy.cucumber;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/java/rahulshettyacademy/cucumber",
    glue = "rahulshettyacademy.stepdefinitions",
    tags = "@EValidation or @Regression",
    monochrome = true,
    plugin = {
        "pretty",
        "html:target/cucumber.html",
        "json:target/cucumber.json"
    }
)
public class TestNGTestRunner extends AbstractTestNGCucumberTests {

}