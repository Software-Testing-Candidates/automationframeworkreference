package com.shire.base;

import com.shire.core.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;


import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class BaseTest 
{
	protected WebDriver driver;
	protected WebDriverWait wait;
	protected Properties config = new Properties();
	
	@BeforeMethod
	public void setUp() throws IOException {
	try (FileInputStream fis = new FileInputStream("src/test/resources/config.properties")) {
	config.load(fis);
	}
	String browserFromMaven = System.getProperty("browser");
	String browser = (browserFromMaven != null && !browserFromMaven.isBlank()) ? browserFromMaven : config.getProperty("browser", "chrome");


	DriverFactory.initDriver(browser);
	driver = DriverFactory.getDriver();


	long explicitWait = Long.parseLong(config.getProperty("explicitWait", "15"));
	long pageLoadTimeout = Long.parseLong(config.getProperty("pageLoadTimeout", "30"));
	driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(pageLoadTimeout));
	wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWait));


	driver.get(config.getProperty("baseUrl"));
	}
	
	@AfterMethod(alwaysRun = true)
	public void tearDown() {
	DriverFactory.quitDriver();
	}

}
