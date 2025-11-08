package com.coverFox.Pages;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.coverFox.Utility.Utility;





public class coverfox_member_details_page {

	// variable
	@FindBy(id = "Age-You")
	private WebElement YourAge;
	@FindBy(xpath = "//div[text()='Next']")
	private WebElement NextBtn;

	// Constructor
	public coverfox_member_details_page(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	// Methods
	public void SelectYourAge() throws EncryptedDocumentException, IOException {


		Utility.SelectDropdown(YourAge, Utility.readDataFromExcelSheet("velocity", 1, 9));
	}

	public void ClickOnNextBtn() {
		NextBtn.click();
	}
}
