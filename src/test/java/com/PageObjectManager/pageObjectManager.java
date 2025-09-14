package com.PageObjectManager;

import com.PageObjectModel.LoginPage;
import com.PageObjectModel.SearchPage;
import com.Utility.Filereadermanager;

public class pageObjectManager {
	
	private LoginPage loginPage;
	private Filereadermanager fileReader;
	private static pageObjectManager pageObjectManager;
	private static SearchPage searchpage;
	
	public LoginPage getLoginPage() {//default method will created by using getter
		
		if (loginPage == null){
			loginPage = new LoginPage();
		}
		return loginPage;
	}
	public Filereadermanager getFileReader() {
		
		if (fileReader == null) {
			fileReader = new Filereadermanager();
		}
		return fileReader;
	}
	public static pageObjectManager getPageObjectManager() {
		if (pageObjectManager == null) {
			pageObjectManager = new pageObjectManager();
		}
		return pageObjectManager;
	}

	public SearchPage getSearchpage() {
		if (searchpage == null) {
			searchpage = new SearchPage();
	}
		return searchpage;
	}
}
