package Cucumber;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/java/Cucumber",
        glue = "Stepdefinitions",
        monochrome = true,
        plugin = {"pretty","html:target/Cucumber.html"}
)

public class TestRunner extends AbstractTestNGCucumberTests {

}
