package TestRunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features="src/test/java/Features/LocationAPIValidations.feature",
glue= {"stepDefinitions"},
plugin = {
        "pretty",
        "json:target/jsonReports/cucumber.json",  
        "html:target/cucumber-html-report.html"
    },
monochrome = true
		
		)
public class TestRunner {

}
