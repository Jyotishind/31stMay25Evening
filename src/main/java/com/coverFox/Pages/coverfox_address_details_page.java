package com.coverFox.Pages;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.coverFox.Utility.Utility;



public class coverfox_address_details_page {
	
	//variable
	@FindBy(className = "mp-input-text")private WebElement pincodefield;
	@FindBy(id = "want-expert")private WebElement MobileNoField;
	@FindBy(xpath = "//div[text()='Continue']")private WebElement ContinueBtn;
	@FindBy(xpath="//div[contains(text(),'pincode')]")private WebElement pincodeErrormsg;
	@FindBy(xpath="//div[contains(text(),'mobile no')]")private WebElement MobileErrormsg;
	
	//Constructor
	 public coverfox_address_details_page(WebDriver driver)
	 {
		 PageFactory.initElements(driver, this);
	 }
     
	 //Methods
	 public void PinCodeField() throws EncryptedDocumentException, IOException
	 {
		 pincodefield.sendKeys(Utility.readDataFromExcelSheet("velocity", 1, 10));
	 }
	 public void MobileNumField() throws EncryptedDocumentException, IOException
	 {
		 MobileNoField.sendKeys(Utility.readDataFromExcelSheet("velocity", 1, 5));
	 }
	 public void ClickOnContinueBtn()
	 {
		 ContinueBtn.click();
	 }
	 public String  PincodeErrorMsg()
	 {
		 return pincodeErrormsg.getText();
	 }
	 public String MobileNoErrorMsg()
	 {
		return MobileErrormsg.getText();
	 }
}
