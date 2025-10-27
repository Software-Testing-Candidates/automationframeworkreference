package com.shire.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private final By emailInput   = By.name("email");        // exact match from DOM
    private final By passwordInput = By.name("password");    // appears after Continue
    private final By submitBtn     = By.cssSelector("form button[type='submit']"); // Continue/Sign In (same button)

    public LoginPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    // Step 1: Enter email and click Continue
    public LoginPage enterEmail(String email) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", el);
        el.clear();
        el.sendKeys(email);
        return this;
    }

    public LoginPage clickContinue() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(submitBtn));
        try { btn.click(); }
        catch (Exception e) { ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn); }
        // wait until password input appears
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput));
        return this;
    }

    // Step 2: Enter password and click Sign In
    public LoginPage enterPassword(String pwd) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput));
        el.clear();
        el.sendKeys(pwd);
        return this;
    }

    public void clickSignIn() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(submitBtn));
        try { btn.click(); }
        catch (Exception e) { ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn); }
    }
}		
		
