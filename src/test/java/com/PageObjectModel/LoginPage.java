package com.PageObjectModel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Interface_Elements.LoginPageInterfaceElements;
import com.PageObjectManager.pageObjectManager;
import com.base.BaseClass;

public class LoginPage extends BaseClass implements LoginPageInterfaceElements {
	
	@FindBy(xpath = userName_xpath)
	private WebElement userName;
	
	@FindBy(xpath = password_xpath)
	private WebElement password;
	
	@FindBy(css = login_css)
	private WebElement login;
	
	public LoginPage() {
		PageFactory.initElements(driver, this);//class name & Method will be same in Constructor. this current class reference
	}
	
	public void validlogin() {

	clickOnElement(userName);
	valuepass(userName, pageObjectManager.getPageObjectManager().getFileReader().getDataProperty("username"));
	valuepass(password, pageObjectManager.getPageObjectManager().getFileReader().getDataProperty("password"));
	clickOnElement(login);
	}

}
