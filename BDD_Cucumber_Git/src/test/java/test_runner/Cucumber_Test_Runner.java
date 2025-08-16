package test_runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		tags="",
		features = {"src/test/resources/feature_file"},
		glue = {"step_definitions"},
		plugin = {"pretty", "html:target/html-report.html"}
		
		)

public class Cucumber_Test_Runner extends AbstractTestNGCucumberTests{

}
