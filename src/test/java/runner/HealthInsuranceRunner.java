package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = {

		"/Users/amarwattamwar/31stMay25Evening/src/test/resources/coverFoxFeatures/Example.feature"
		},
          glue = {"stepDefinitions" ,"hooks"},
          plugin={"pretty","html:target/cucumber-reports/reports.html"}, publish=true, dryRun = true

)
public class HealthInsuranceRunner extends AbstractTestNGCucumberTests {

}
