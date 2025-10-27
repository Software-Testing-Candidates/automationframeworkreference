package com.shire.core;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class DriverFactory {
	private static final ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();
	public static void initDriver(String browser) {
		if (browser == null) browser = "chrome";
		switch (browser.toLowerCase()) {
		case "firefox":
		WebDriverManager.firefoxdriver().setup();
		FirefoxOptions fOpts = new FirefoxOptions();
		fOpts.addArguments("--width=1366", "--height=768");
		tlDriver.set(new FirefoxDriver(fOpts));
		break;
		case "chrome":
		default:
		WebDriverManager.chromedriver().setup();
		ChromeOptions cOpts = new ChromeOptions();
		cOpts.addArguments("--start-maximized");
		tlDriver.set(new ChromeDriver(cOpts));
		break;
		}
		}


		public static WebDriver getDriver() {
		return tlDriver.get();
		}


		public static void quitDriver() {
		WebDriver driver = tlDriver.get();
		if (driver != null) {
		driver.quit();
		tlDriver.remove();
		}
		}

}
