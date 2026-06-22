package com.smoothops.base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.smoothops.actiondriver.ActionDriver;
import com.smoothops.utilities.LoggerManager;

public class BaseClass {

	protected static Properties prop;
	protected static WebDriver driver;
	private static ActionDriver actionDriver;
	public static final Logger logger = LoggerManager.getLogger(BaseClass.class);

	// Load the COnfiguration file
	@BeforeSuite
	public void loadConfig() throws IOException {
		prop = new Properties();
		FileInputStream fis = new FileInputStream("src/main/resources/config.properties");
		prop.load(fis);
		logger.info("config.properties file loaded");
		
	}
	
	// Initialized the WebDriver based on browser define in config.properties file

	private void launchBrowser() {
		String browser = prop.getProperty("browser");

		if (browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver(); 
			logger.info("Chrome Driver instance is created");
		} else if (browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
			logger.info("FireFox Driver instance is created");
		} else if (browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
			logger.info("Edge Driver instance is created");
		} else {
			throw new IllegalArgumentException("Browser Not Supported" + browser);
		}
	}
	
	//Configure Browser Settings such as IMPLICIT WAIT, MAXIMIZE THE BROWSER, NAVIGATE TO URL
	private void configureBrowser() {
		// Implicit wait
				int implicitWait = Integer.parseInt(prop.getProperty("implicitWait"));
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));

				// Maximize the Browser
				driver.manage().window().maximize();

				try {
					// Navigate To URL
					driver.get(prop.getProperty("url"));
				} catch (Exception e) {
					System.out.println("Failed to navigate to the url:"+e.getMessage());
				}
	}

	@BeforeMethod
	public void setUp() throws IOException {
		System.out.println("setting up webdriver for:" +this.getClass().getSimpleName());
		launchBrowser();
		configureBrowser();
		staticWait(2);
		logger.info("WebDriver Initialized and Browser Maximised");

		//Initialize the ActionDriver once ---> SINGLETON DESIGN PATTERN
		if(actionDriver == null) {
			actionDriver = new ActionDriver(driver);
//			System.out.println("ACtionDriver Instance is created ");
			logger.info("ActionDriver instance is created");
		}
		
	}

	// Quit --quit will closed all the browser
	// Close --close will closed only active window
	@AfterMethod
	public void tearDown() {
		if (driver != null) {
			try {
				driver.quit();
			} catch (Exception e) {
				System.out.println("Unable to quit the driver:" +e.getMessage());
			}
		}
//		System.out.println("WebDriver Instance is closed. ");
		logger.info("WebDriver Instance is closed. ");
		driver = null;
		actionDriver = null;
		
	}
	
	//Prop Getter Method for prop
	public static Properties getProp() {
		return prop;
	}

	//Getter Method for WebDriver
	public static WebDriver getDriver() {
		if(driver == null) {
			System.out.println("WebDriver is not initialized");
			throw new IllegalStateException("WebDriver is not intialized"); 
		}
		return driver;
	}
	
	
	//Getter  Method for ActionDriver
	public static ActionDriver getActionDriver() {
		if(actionDriver == null) {
			System.out.println("ActionDriver is not initialized");
			throw new IllegalArgumentException("ActionDriver is not initialized ");
		}
		return actionDriver;	
	}
	
	//Static wait for pause
	public void staticWait(int seconds) {
		LockSupport.parkNanos(TimeUnit.SECONDS.toNanos(seconds));
	}
}
