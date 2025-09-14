package com.runnerclasses;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.base.BaseClass;

public class Test_Runner extends BaseClass {
	
	public static void main(String[] args) throws InterruptedException {
		
		launchBrowser("Chrome");
		launchUrl("https://www.saucedemo.com/");
		
		WebElement username = driver.findElement(By.xpath("(//input[@class='input_error form_input'])[1]"));
		valuepass(username, "visual_user");
		
		WebElement pwd = driver.findElement(By.xpath("//input[@type='password']"));
		valuepass(pwd, "secret_sauce");
		
		WebElement login = driver.findElement(By.xpath("//input[@id='login-button']"));
		click(login);
		
		Thread.sleep(5000);
		
		WebElement backpack = driver.findElement(By.xpath("(//button[@class='btn btn_primary btn_small btn_inventory '])[1]"));
		click(backpack);
		
		WebElement pick = driver.findElement(By.xpath("//span[@class='shopping_cart_badge']"));
		click(pick);
		
		navigate("Refresh");
		
		WebElement item = driver.findElement(By.xpath("//div[@class='cart_item_label']"));
		elementIsDisplayed(item);
		
		WebElement item2 = driver.findElement(By.xpath("//div[@class='cart_item_label']"));
		elementIsDisplayed(item2);
	}

	private static void click(org.openqa.selenium.WebElement login) {
		// TODO Auto-generated method stub
		
	}
}
