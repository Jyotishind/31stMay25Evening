package com.coverFox.Utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class Utility {

	//dropdown
	public static void SelectDropdown(WebElement webElement,  String value)
	{
		Select select = new Select(webElement);
		select.selectByVisibleText(value);
	}
	//Read data from Property file
	public static String readDataFromPropertyFile(String key) throws IOException
	{
		Properties property = new Properties();
		FileInputStream MyFile = new FileInputStream(
				"C:\\Users\\shind\\eclipse-workspace\\31May_BDD\\src\\main\\resources\\config\\config.properties" );
		property.load(MyFile);
		String value = property.getProperty(key);
		System.out.println("Reading "+ key +"and value is " + value);
		return value;
	}
	//Read data from Excel  Sheet
	public static String readDataFromExcelSheet(String sheetName,int row,int cell) throws EncryptedDocumentException, IOException
	{
		FileInputStream myFile = new FileInputStream("D:\\31MayTesting documents\\Automation\\Worksheet.xlsx");
		Sheet sheet = WorkbookFactory.create(myFile).getSheet(sheetName);
		String testdata = sheet.getRow(row).getCell(cell).getStringCellValue();
		System.out.println("Reading data from Excel "+ testdata);
		return testdata;
		
	}
}
