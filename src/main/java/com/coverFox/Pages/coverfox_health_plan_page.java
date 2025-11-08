package com.coverFox.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class coverfox_health_plan_page {

	// variable
	@FindBy(xpath = "//div[text()=' Next ']")
	private WebElement NextBtn;

	// constructor
	public coverfox_health_plan_page(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	// Methods

	public void ClickOnNextBtn() {
		NextBtn.click();
	}
}
