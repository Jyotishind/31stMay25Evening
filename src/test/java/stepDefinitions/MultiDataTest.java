package stepDefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class MultiDataTest {

	@When("I provide {string} and click on next button")
	public void i_provide_and_click_on_next_button(String age) {
	    // Write code here that turns the phrase above into concrete actions
	    System.out.println("I provide age as " + age + " and click on next button");
	}

	@When("I provide {string} {string} and click on continue button")
	public void i_provide_and_click_on_continue_button(String pincode, String mobNumber) {
	    // Write code here that turns the phrase above into concrete actions
	    System.out.println("I provide pincode as  " + pincode +"mobNumber as"+mobNumber+ " and click on continue button");
	}

	@Then("matching Health Insurace Plans should be displayed as {string}")
	public void matching_health_insurace_plans_should_be_displayed_as(String result) {
	    // Write code here that turns the phrase above into concrete actions
	    System.out.println("matching Health Insurace Plans should be displayed as "+ result);
	}


}
