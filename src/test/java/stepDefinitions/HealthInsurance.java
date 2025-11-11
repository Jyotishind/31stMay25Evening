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

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HealthInsurance {
	
	coverfoxHomepage coverfoxHomepage = new coverfoxHomepage(DriverFactory.getDriver());
	coverfox_health_plan_page coverHealth_plan_page = new coverfox_health_plan_page(DriverFactory.getDriver());
	coverfox_member_details_page coverfox_member_details_page = new coverfox_member_details_page(DriverFactory.getDriver());
	coverfox_address_details_page coverfoAddress_details_page= new coverfox_address_details_page(DriverFactory.getDriver());
	coverfox_Result coverfox_Result = new coverfox_Result(DriverFactory.getDriver());
	
	
	@Given("I am on home page")
	public void i_am_on_home_page() {
	    // Write code here that turns the phrase above into concrete actions
	   System.out.println("I am on home page");
	}
	   

	@When("I Click on get started button")
	public void i_click_on_get_started_button() throws InterruptedException {
	    Thread.sleep(2000);
	  System.out.println("I Click on get started button");
	  coverfoxHomepage.ClickOnGetStartedBtn();
	}

	@When("I Click on next button")
	public void i_click_on_next_button() throws InterruptedException {
		 Thread.sleep(2000);
		System.out.println("I Click on next button");
		coverHealth_plan_page.ClickOnNextBtn();
	}

	@When("I Provide age and click on next button")
	public void i_provide_age_and_click_on_next_button() throws EncryptedDocumentException, IOException, InterruptedException {
		 Thread.sleep(2000);
		System.out.println("I Provide age and click on next button");
		coverfox_member_details_page.SelectYourAge();
		coverfox_member_details_page.ClickOnNextBtn();
		
	}

	@When("I provide pincode ,mobNumber and click on continue button")
	public void i_provide_pincode_mob_number_and_click_on_continue_button() throws EncryptedDocumentException, IOException, InterruptedException {
		 Thread.sleep(2000);
		System.out.println("I provide pincode ,mobNumber and click on continue button");
		coverfoAddress_details_page.PinCodeField();
		coverfoAddress_details_page.MobileNumField();
		coverfoAddress_details_page.ClickOnContinueBtn();
	}

	@Then("matching Health Insurace Plans should be displayed")
	public void matching_health_insurace_plans_should_be_displayed() throws InterruptedException {
		 Thread.sleep(3000);
		System.out.println("matching Health Insurace Plans should be displayed");
		  String actualResult = coverfox_Result.Matchingpalns();
		  Reporter.log("actual result is "+actualResult,true);
		  Reporter.log("changes made by Akanksha", true);
	}


}
