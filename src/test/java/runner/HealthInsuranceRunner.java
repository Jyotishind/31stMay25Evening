package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = {
//		"C:\\Users\\shind\\eclipse-workspace\\31May_BDD\\src\\test\\resources\\FeatureFile\\MultipleDataTest.feature"
//		"C:\\Users\\shind\\eclipse-workspace\\31May_BDD\\src\\test\\resources\\FeatureFile\\MultipleScenarious.feature"
//		"C:\\Users\\shind\\eclipse-workspace\\31May_BDD\\src\\test\\resources\\FeatureFile\\MultiTestData.feature"
//		"C:\\Users\\shind\\eclipse-workspace\\31May_BDD\\src\\test\\resources\\FeatureFile\\DataTable.feature"
//		"C:\\Users\\shind\\eclipse-workspace\\31May_BDD\\src\\test\\resources\\FeatureFile\\Example.feature"
//		"C:\\Users\\shind\\eclipse-workspace\\31May_BDD\\src\\test\\resources\\FeatureFile\\ExampleOutline.feature"
//		"C:\\Users\\shind\\eclipse-workspace\\31May_BDD\\src\\test\\resources\\FeatureFile\\Hook_Example.feature"
//		"C:\\Users\\shind\\eclipse-workspace\\31May_BDD\\src\\test\\resources\\coverFoxFeatures\\Coverfox.feature"
		"C:\\Users\\shind\\eclipse-workspace\\31May_BDD\\src\\test\\resources\\coverFoxFeatures\\Example.feature"
		},
          glue = {"stepDefinitions" ,"hooks"},
          plugin={"pretty","html:target/cucumber-reports/reports.html"}, publish=true, dryRun = true

)
public class HealthInsuranceRunner extends AbstractTestNGCucumberTests {

}
