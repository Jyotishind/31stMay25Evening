package stepDefinitions;

import java.util.List;

import org.testng.Reporter;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class DataTableStudy {

	@Given("I am on login page")
	public void i_am_on_login_page() {
	    // Write code here that turns the phrase above into concrete actions
	 Reporter.log("I am on login page", true);
	}

	@When("I provide details and click on login button")
	public void i_provide_details_and_click_on_login_button(io.cucumber.datatable.DataTable dataTable) {
	    //reading data table using list
		List<List<String>> tabledata = dataTable.asLists();
		List<String> list1 = tabledata.get(1);
		String UserName = list1.get(0);
		String Password = list1.get(1);
		String msg = list1.get(2);
		Reporter.log(UserName, true);
		Reporter.log(Password, true);
		Reporter.log(msg, true);
	}

	@Then("I should navigate to inbox")
	public void i_should_navigate_to_inbox() {
	    // Write code here that turns the phrase above into concrete actions
        Reporter.log("I should navigate to inbox", true);
	}


}
