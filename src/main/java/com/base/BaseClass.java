package com.base;

import java.awt.AWTException;
import java.awt.Desktop;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.logging.FileHandler;

import javax.imageio.ImageIO;

import org.junit.Assert;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

	public abstract class BaseClass {
		
	protected static WebDriver driver;
	private static String currentURL;
	protected static WebDriver wait;
	protected static File file;
	protected static ExtentReports extentReports;
	
	
	protected static WebDriver launchBrowser(String name) {

		try {
			if (name.equalsIgnoreCase("Chrome")) {

				driver = new ChromeDriver();

			}

			else if (name.equalsIgnoreCase("Firefox")) {

				driver = new FirefoxDriver();
			} else if (name.equalsIgnoreCase("Edge")) {

				driver = new EdgeDriver();
			}
		} catch (Exception e) {
			Assert.fail("Error: Invaild input!!" + e.getMessage());
		}
		driver.manage().window().maximize();
		return driver;
	}
	


	protected static void launchUrl(String url) {

		try {
			driver.get(url);

			driver.manage().window().maximize();

		} catch (Exception e) {
			Assert.fail("Error occured during launcing url" + e.getMessage());
		}
	}
	
	protected static void validation(WebElement actual, String exepected) {
		
		try {
			Assert.assertEquals(actual.getText(), exepected);
			System.out.println(actual.getText());
		} catch (Exception e) {
			Assert.fail("Error occured during Validation");
		}
	}

	protected static void valuepass(WebElement element, String value) {

		try {
			element.sendKeys(value);
		} catch (Exception e) {
			Assert.fail("Error occured during sendkeys value not given" + e.getMessage());
		}
	}

	protected static void clickOnElement(WebElement element) {
		try {
		element.click();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
	}

	protected static void alert(String option) {

		try {
			Alert alert = driver.switchTo().alert();

			if (option.equalsIgnoreCase("accept")) {
				alert.accept();
			}

			else if (option.equalsIgnoreCase("dismiss"));
			alert.dismiss();
			
		} catch (Exception e) {
			Assert.fail("Alert function not worked" + e.getMessage());

		}
	}

	protected static void navigate(String option) {

		try {

			if (option.equalsIgnoreCase("back")) {
				driver.navigate().back();
			}

			else if (option.equalsIgnoreCase("forward")) {
				driver.navigate().forward();
			} else if (option.equalsIgnoreCase("refresh")) {
				driver.navigate().refresh();
			}
		} catch (Exception e) {
			Assert.fail("options not worked" + e.getMessage());
		}
	}

	protected static boolean elementIsDisplayed(WebElement element) {

		try {

			if (element.isDisplayed()) {
				System.out.println("is displayed");
			}

			else {
				System.out.println("is not displayed");
			}

		} catch (Exception e) {
			Assert.fail("options not worked" + e.getMessage());
		}
		return false;
	}

	protected static boolean elementIsSelected(WebElement element) {

		try {

			if (element.isSelected()) {
				System.out.println("selected");
			}

			else {
				System.out.println("not selected");
			}

		} catch (Exception e) {
			Assert.fail("options not worked" + e.getMessage());
		}
		return false;
	}

	protected static void elementIsEnabled(WebElement element) {

		try {

			if (element.isEnabled()) {
				System.out.println("is displayed");
			}

			else {
				System.out.println("is not displayed");
			}

		} catch (Exception e) {
			Assert.fail("options not worked" + e.getMessage());
		}
	}

	protected static void actions(WebElement element, String options) {
		Actions act = new Actions(driver);
		try {
			if (options.equalsIgnoreCase("click")) {
				act.click(element).perform();
			} else if (options.equalsIgnoreCase("doubleclick")) {
				act.doubleClick(element).perform();
			} else if (options.equalsIgnoreCase("rightclick")) {
				act.contextClick(element).perform();
			} else if (options.equalsIgnoreCase("hold")) {
				act.clickAndHold(element).perform();
			} else if (options.equalsIgnoreCase("release")) {
				act.release(element).perform();
			} else if (options.equalsIgnoreCase("move")) {
				act.moveToElement(element).perform();
			}
		} catch (Exception e) {
			Assert.fail("actions not perform" + e.getMessage());
		}
	}

	protected static void navigateTo(String URL) {
		driver.navigate().to(URL);
	}

	protected static void frame(String type, String value) {
		if (type.equalsIgnoreCase("index")) {
			
		int value1 = Integer.parseInt(value);
		WebDriver frame = driver.switchTo().frame(value1);
		}
	else if(type.equalsIgnoreCase("idname")){
		driver.switchTo().frame(value);
	}
	else if(type.equalsIgnoreCase("elementname")) {
		WebElement element = driver.findElement(By.name(value));
		driver.switchTo().frame(element);
	}
	}
	protected static void frameParent() {
				driver.switchTo().parentFrame();
			}
	
	protected static void frameDefault() {
				driver.switchTo().parentFrame();
			}

	protected static void switchhandle(String tab) {
				
				Set<String> windowHandles = driver.getWindowHandles();
				List<String> wH = new ArrayList<String>(windowHandles);
				int tabnum = Integer.parseInt(tab);
				String window = wH.get(tabnum);
				driver.switchTo().window(window);
			}

	protected static void title() { 
				String title = driver.getTitle();
				return;
			}

	protected static String currentURL() { 
				String currentURL = driver.getCurrentUrl();
				return currentURL;
			}

	protected static String text(WebElement element) { 
				String text = element.getText();
				return text;
}

	protected static void attribute(WebElement element, String attribute) {
				
				try {
					String attribute2 = element.getAttribute(attribute);
					System.out.println(attribute2);
				} catch (Exception e) {
					Assert.fail("attribute not found" +e.getMessage());
				}
			}

	protected static void staticWait(int sec) throws InterruptedException {
				Thread.sleep(sec*1000);	
			}

	protected static void implicitwait(int sec) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(sec));
	}

	protected static void waitForVisibility(WebElement element) {
		((FluentWait<WebDriver>) wait).until(ExpectedConditions.visibilityOf(element));
	}

	protected static void waitForClickability(WebElement element) {
		((FluentWait<WebDriver>) wait).until(ExpectedConditions.elementToBeClickable(element));
	}

	protected static void waitForAlert() {
		Alert alert = ((FluentWait<WebDriver>) wait).until(ExpectedConditions.alertIsPresent());
	}
	
	protected static void screenshot(String filename) throws IOException {
		
		Date currentDate = new Date();
		System.out.println(currentDate);
		
		String datefile = currentDate.toString().replace("", "_").replace(":", "_");
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("C:\\Users\\PARKING\\eclipse-workspace\\Selenium_Concepts\\TS_Fullpageimage"+datefile+".png");
//		FileHandler.copy(src, dest);
	}

	protected static void fullscreenrobot(String filename) throws IOException, AWTException {
		
		Robot robot = new Robot();
		
		Rectangle screenRect = new Rectangle(Toolkit.getDefaultToolkit().getScreenSize());
		BufferedImage desktopimage = robot.createScreenCapture(screenRect);
		
		File desktopFile = new File("C:\\Users\\PARKING\\eclipse-workspace\\Selenium_Concepts\\TS_Fullpageimage"+filename+"new.png");
		ImageIO.write(desktopimage, "png", desktopFile);
	}
	
	protected static void scroll(int distance) {
		try {
			JavascriptExecutor js = (JavascriptExecutor) driver;
			Thread.sleep(3000);
			Object executeScript = js.executeScript("window.scrollBy(0," + distance +");");//----Scroll down
		} catch (InterruptedException e) {
			Assert.fail("actions not scroll up and down" + e.getMessage());
		}
	}
	protected static void scrolltoElement(WebElement element) {
		try {
			JavascriptExecutor js1 = (JavascriptExecutor) driver;
			js1.executeScript("arguments[0].scrollIntoView();",element);
		} catch (Exception e) {
				Assert.fail("element not scroll" + e.getMessage());
			}
	}
	protected static void elementclick(WebElement element) {
		try {
			JavascriptExecutor js1 = (JavascriptExecutor) driver;
			js1.executeScript("arguments[0].click();",element);
		} catch (Exception e) {
				Assert.fail("element not scroll" + e.getMessage());
			}
}
	protected static void elementvaluepass(WebElement element, String value) {
		try {
			JavascriptExecutor js1 = (JavascriptExecutor) driver;
			js1.executeScript("arguments[0].value='" + value +"';", element);
		} catch (Exception e) {
				Assert.fail("element not scroll" + e.getMessage());
			}
	}
	
	protected static void firstSelectedOption(WebElement element) {
		Select select = new Select(element);
		String text = select.getFirstSelectedOption().getText();
		System.out.println("First selected opton is" + text);
	}
	
	protected static void allSelectedOption(WebElement element) {
		Select select = new Select(element);
		List<WebElement> allSelectedOptions = select.getAllSelectedOptions();
		allSelectedOptions.forEach(Options->System.out.println(Options.getText()));
	}
	
	protected static void deselectall(WebElement element) {
		Select select = new Select(element);
		select.deselectAll();
	}
	protected static void deselectByText(WebElement element, String text) {
		Select select = new Select(element);
		select.deselectByVisibleText(text);
	}
	
	protected static void elementIsMultiple(WebElement element) {
		Select select = new Select(element);
		if(select.isMultiple()) {
			System.out.println("it is multiple dropdown");
		}
		else {
			System.out.println("it is not multiple dropdown");
		}
	}
	public static void extentReportStart(String location) {
		extentReports = new ExtentReports();
		file = new File(location);
		ExtentSparkReporter sparkReporter = new ExtentSparkReporter(file);
		extentReports.attachReporter(sparkReporter);
		extentReports.setSystemInfo("OS",System.getProperty("os.name"));
		extentReports.setSystemInfo("Java Version",System.getProperty("Java.version"));
	}
	
	public static void extentReportTearDown(String location) throws IOException{
		
		extentReports.flush();
		file=new File(location);
		Desktop.getDesktop().browse((file).toURI());
	}
	
	protected String takeScreenshot() throws IOException{
		TakesScreenshot screenshot = (TakesScreenshot) driver;
		String timeStamp = new SimpleDateFormat().format(new Date());
		File scrfile = screenshot.getScreenshotAs(OutputType.FILE);
		File destfile = new File("Screenshort\\.png" +"_"+timeStamp+".png");
//		FileHandler.copy(scrfile, destfile);
		return destfile.getAbsolutePath();
	}
	protected static void submit(WebElement element) {
		element.submit();
	}
	protected static void closeTab() {
		driver.close();
}
	protected void terminate() {
		driver.quit();
}
}