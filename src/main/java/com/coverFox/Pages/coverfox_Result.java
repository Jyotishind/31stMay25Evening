package com.coverFox.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class coverfox_Result {
 //variable 
	@FindBy(xpath = "//div[contains(text(),'Insurance Plans')]")private WebElement plans;
	
	//constructor
	public coverfox_Result(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	//Methods
	public String Matchingpalns()
	{
		String result = plans.getText();
		System.out.println("fetchinf matchinf result");
		String[] temp = result.split(" ");
		String finalResult = temp[0];
		return finalResult;
	
	}
}
