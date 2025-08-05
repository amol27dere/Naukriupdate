package Runnerclass;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		features = "C:\\Users\\Amol\\eclipse-workspace2\\NaukriUpdates\\src\\test\\resources\\feature\\updateprofile.feature",
		glue = {"StepDefinations"},
		
		plugin = {
		        "pretty",
		        "html:target/cucumber-reports.html",
		        "json:target/cucumber.json"
		    },
		    monochrome = true
		
		)


public class updateRunner {

}
