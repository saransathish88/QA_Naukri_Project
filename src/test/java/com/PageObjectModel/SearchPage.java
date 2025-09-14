package com.PageObjectModel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Interface_Elements.SearchPageInterfaceElements;
import com.PageObjectManager.pageObjectManager;
import com.base.BaseClass;

public class SearchPage extends BaseClass implements SearchPageInterfaceElements {
	
	@FindBy(xpath = backpack_xpath)
	private WebElement backpack;
	
//	@FindBy(xpath = "bikelight_xpath")
//	private WebElement bikelight;
//	
//	@FindBy(xpath = "tshirt_xpath")
//	private WebElement tshirt;
	
	@FindBy(xpath = addtocart_xpath)
	private WebElement addtocart;
	
	@FindBy(xpath = gotocart_xpath)
	private WebElement gotocart;
	
	@FindBy(xpath = checkout_xpath)
	private WebElement checkout;
	
	@FindBy(xpath = firstname_xpath)
	private WebElement firstname;
	
	@FindBy(xpath = lastname_xpath)
	private WebElement lastname;
	
	@FindBy(xpath = zip_xpath)
	private WebElement zip;
	
	@FindBy(xpath = submit_xpath)
	private WebElement submit;
	
	@FindBy(xpath = finish_xpath)
	private WebElement finish;
	
	
	public SearchPage() {
		PageFactory.initElements(driver, this);
	}
	
	public void searchProduct() throws InterruptedException {
		Thread.sleep(3000);
		clickOnElement(backpack);
		clickOnElement(addtocart);
		clickOnElement(gotocart);
		clickOnElement(checkout);
		valuepass(firstname,pageObjectManager.getPageObjectManager().getFileReader().getDataProperty("firstname"));
		valuepass(lastname,pageObjectManager.getPageObjectManager().getFileReader().getDataProperty("lastname"));
		valuepass(zip,pageObjectManager.getPageObjectManager().getFileReader().getDataProperty("zip/postalcode"));
		clickOnElement(submit);
		clickOnElement(finish);
	}

}
