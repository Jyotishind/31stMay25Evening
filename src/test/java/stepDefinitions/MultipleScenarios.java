package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class MultipleScenarios {

	@Given("User on home page")
	public void user_on_home_page() {
	    // Write code here that turns the phrase above into concrete actions
	    System.out.println("User on home page");
	}
	@Given("User login to application")
	public void user_login_to_application() {
	    // Write code here that turns the phrase above into concrete actions
		 System.out.println("User on home page");
	}

	@When("User Click on get started button")
	public void user_click_on_get_started_button() {
	    // Write code here that turns the phrase above into concrete actions
	   System.out.println("User Click on get started button");
	}

	@When("User Click on next button")
	public void user_click_on_next_button() {
	    // Write code here that turns the phrase above into concrete actions
	    System.out.println("User Click on next button");
	}

	@When("User Provide age and click on next button")
	public void user_provide_age_and_click_on_next_button() {
	    // Write code here that turns the phrase above into concrete actions
	   System.out.println("User Provide age and click on next button");
	}

	@When("User provide pincode ,mobNumber and click on continue button")
	public void user_provide_pincode_mob_number_and_click_on_continue_button() {
	    // Write code here that turns the phrase above into concrete actions
	    System.out.println("User provide pincode ,mobNumber and click on continue button");
	}

	@When("User should Click on Car Insurance button")
	public void user_should_click_on_car_insurance_button() {
	    // Write code here that turns the phrase above into concrete actions
	    System.out.println("User should Click on Car Insurance button");
	}

	@When("User should provide a valid RTO number and click on view quotes button")
	public void user_should_provide_a_valid_rto_number_and_click_on_view_quotes_button() {
	    // Write code here that turns the phrase above into concrete actions
	    System.out.println("User should provide a valid RTO number and click on view quotes button");
	}

	@When("User should provide a valid detail and click on view quotes button")
	public void user_should_provide_a_valid_detail_and_click_on_view_quotes_button() {
	    // Write code here that turns the phrase above into concrete actions
	    System.out.println("User should provide a valid detail and click on view quotes button");
	}

	@Then("User should get a plan details")
	public void user_should_get_a_plan_details() {
	    // Write code here that turns the phrase above into concrete actions
	    System.out.println("User should get a plan details");
	}

	@When("User should Click on Bike Insurance button")
	public void user_should_click_on_bike_insurance_button() {
	    // Write code here that turns the phrase above into concrete actions
	   System.out.println("User should Click on Bike Insurance button");
	}

	@When("User should provide a valid RTO number and select your policy is expired or not and click on view quotes")
	public void user_should_provide_a_valid_rto_number_and_select_your_policy_is_expired_or_not_and_click_on_view_quotes() {
	    // Write code here that turns the phrase above into concrete actions
	  System.out.println("User should provide a valid RTO number and select your policy is expired or not and click on view quotes");
	}

	@When("User should select a  bike manufacturer and click on view quotes button")
	public void user_should_select_a_bike_manufacturer_and_click_on_view_quotes_button() {
	    // Write code here that turns the phrase above into concrete actions
	   System.out.println("User should select a  bike manufacturer and click on view quotes button");
	}


}
