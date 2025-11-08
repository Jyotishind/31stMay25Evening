package hooks;

import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.Reporter;

import com.coverFox.DriverConfig.DriverFactory;
import com.coverFox.Utility.Utility;

import io.cucumber.java.After;

import io.cucumber.java.Before;
import io.cucumber.java.Scenario;


public class Hooks {
	@Before
	public void launchBrowser() throws IOException  {
		DriverFactory.initBrowser(Utility.readDataFromPropertyFile("browser"));
	}
	@After(order=1)
	public void teardown()
	{
		DriverFactory.getDriver().quit();
	}
	@After 
	public void takeScreenhot(Scenario scenario) {
		boolean result = scenario.isFailed();
		if(result)
		{
			byte[] Screenshot = ((TakesScreenshot)DriverFactory.getDriver()).getScreenshotAs(OutputType.BYTES);
			scenario.attach(Screenshot, "image/png", scenario.getName());
			Reporter.log("Taking Screenshot",true);
		}
	}
}
