package com.runnerclasses;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.PageObjectManager.pageObjectManager;
import com.Utility.Filereadermanager;
import com.base.BaseClass;

public class SauceRunner extends BaseClass  {
	
	public static void main(String [] args) throws InterruptedException {
		
		launchBrowser(pageObjectManager.getPageObjectManager().getFileReader().getDataProperty("browser"));
		launchUrl(pageObjectManager.getPageObjectManager().getFileReader().getDataProperty("url"));		
		pageObjectManager.getPageObjectManager().getLoginPage().validlogin();
		
//		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(3000));
//		
//		wait.until(ExpectedConditions.visibilityOf(element));
		
		pageObjectManager.getPageObjectManager().getSearchpage().searchProduct();
		
	}
}
