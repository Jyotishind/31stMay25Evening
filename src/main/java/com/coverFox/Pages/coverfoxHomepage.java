package com.coverFox.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class coverfoxHomepage {

//variable
	@FindBy(xpath = "//div[text()='Female']")
	private WebElement FemaleGender;
	@FindBy(xpath = "//button[text()='Get Started']")
	private WebElement GetStartedBtn;

// constructor
	public coverfoxHomepage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
//methods

	public void ClickOnFemaleGender() {
		FemaleGender.click();
		System.out.println("Clicling on FemaleGenderbox");
	}

	public void ClickOnGetStartedBtn() {
		GetStartedBtn.click();
	}
}
