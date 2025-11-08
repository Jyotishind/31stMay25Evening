package stepDefinitions;

import org.testng.Reporter;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class OutlineExample {

	@Given("User on Home page")
	public void user_on_home_page() {
		// Write code here that turns the phrase above into concrete actions
		Reporter.log("user on Home page", true);
	}

	@When("User click on Get Started Button")
	public void user_click_on_get_started_button() {
		// Write code here that turns the phrase above into concrete actions
		Reporter.log("user click on Get Started Button", true);
	}

	@When("User click on Next Button")
	public void user_click_on_next_button() {
		// Write code here that turns the phrase above into concrete actions
		Reporter.log("user click on next button", true);
	}

	@When("User should enter  {string} and click on Next Button")
	public void user_should_enter_and_click_on_next_button(String age) {
		// Write code here that turns the phrase above into concrete actions
		Reporter.log("user should select their age as" + age + " and click on next button", true);
	}

	@When("User should enter {string} and {string} and click on Continue Button")
	public void user_should_enter_and_and_click_on_continue_button(String pincode, String mobileNumber) {
		// Write code here that turns the phrase above into concrete actions
		Reporter.log("user should enter a pincode as " + pincode + " and mobile number as" + mobileNumber
				+ "and click on continue button", true);
	}

	@Then("User get the \\/matching {string}")
	public void user_get_the_matching(String Result) {
		// Write code here that turns the phrase above into concrete actions
		Reporter.log("user get the matching policy result as" + Result, true);
	}

}
