package stepDefinitions;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Reporter;

import com.coverFox.DriverConfig.DriverFactory;
import com.coverFox.Pages.coverfoxHomepage;
import com.coverFox.Pages.coverfox_Result;
import com.coverFox.Pages.coverfox_address_details_page;
import com.coverFox.Pages.coverfox_health_plan_page;
import com.coverFox.Pages.coverfox_member_details_page;

import io.cucumber.java.en.*;

public class Ex_scenario {

	coverfoxHomepage coverfoxHomepage = new coverfoxHomepage(DriverFactory.getDriver());
	coverfox_health_plan_page coverHealth_plan_page = new coverfox_health_plan_page(DriverFactory.getDriver());
	coverfox_member_details_page coverfox_member_details_page = new coverfox_member_details_page(DriverFactory.getDriver());
	coverfox_address_details_page coverfoxAddress_details_page= new coverfox_address_details_page(DriverFactory.getDriver());
	coverfox_Result coverfox_Result = new coverfox_Result(DriverFactory.getDriver());
	
	@Given("user on Home page")
	public void user_on_home_page() {
		// Write code here that turns the phrase above into concrete actions
	
		Reporter.log("user on Home page", true);
		
	}

	@When("user click on Get Started Button")
	public void user_click_on_get_started_button() throws InterruptedException {
		Thread.sleep(2000);
		// Write code here that turns the phrase above into concrete actions
		 coverfoxHomepage.ClickOnGetStartedBtn();
		Reporter.log("user click on Get Started Button", true);
	}

	@When("user click on next button")
	public void user_click_on_next_button() throws InterruptedException {
		Thread.sleep(2000);
		// Write code here that turns the phrase above into concrete actions
		coverHealth_plan_page.ClickOnNextBtn();
		Reporter.log("user click on next button", true);
	}


@When("user Provide age as {string} and click on next button")
public void user_provide_age_as_and_click_on_next_button(String string) throws InterruptedException, EncryptedDocumentException, IOException {
   Thread.sleep(2000);
   coverfox_member_details_page.SelectYourAge();
   coverfox_member_details_page.ClickOnNextBtn();
}

	@When("user should enter a pincode as {string} and mobileNumber as {string} and click on continue button")
	public void user_should_enter_a_pincode_as_and_mobile_number_as_and_click_on_continue_button(String pincode,
			String mobileNumber) throws EncryptedDocumentException, IOException, InterruptedException {
		Thread.sleep(2000);
		// Write code here that turns the phrase above into concrete actions
	coverfoxAddress_details_page.PinCodeField();
	coverfoxAddress_details_page.MobileNumField();
		Reporter.log("user should enter a pincode as " + pincode + " and mobile number as" + mobileNumber
				+ "and click on continue button", true);
	}

	@Then("user get the matching policy result as {string}")
	public void user_get_the_matching_policy_result_as(String result) throws InterruptedException {
		Thread.sleep(2000);
		// Write code here that turns the phrase above into concrete actions
		coverfox_Result.Matchingpalns();
		Reporter.log("user get the matching policy result as" + result, true);
	}
	
	

	@When("user click on continue button")
	public void user_click_on_continue_button() throws InterruptedException {
		Thread.sleep(2000);
	    // Write code here that turns the phrase above into concrete actions
		coverfoxAddress_details_page.ClickOnContinueBtn();
	  
	}

	@Then("Validate error messages")
	public void validate_error_messages() throws InterruptedException {
		Thread.sleep(2000);
	    // Write code here that turns the phrase above into concrete actions
		coverfoxAddress_details_page.PincodeErrorMsg();
		coverfoxAddress_details_page.MobileNoErrorMsg();
		
		Reporter.log("changes ,made by pranjali", true);
	}




}
