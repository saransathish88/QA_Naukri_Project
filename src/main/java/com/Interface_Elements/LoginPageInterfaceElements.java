package com.Interface_Elements;

public interface LoginPageInterfaceElements {

	
	String userName_xpath = "//input[contains(@ id, 'user-name')]"; //basic xpath with contains
	
	String password_xpath = "//input[@id='password']"; //basic xpath
	
	String login_css = "input#login-button"; //CSS Selector By ID
	
}
