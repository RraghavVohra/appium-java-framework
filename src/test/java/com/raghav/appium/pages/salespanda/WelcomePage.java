package com.raghav.appium.pages.salespanda;

import com.raghav.appium.pages.BasePage;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page object for the SalesPanda welcome screen (sign-in options).
 */
public class WelcomePage extends BasePage {

    // Stable marker: the carousel text above it auto-slides, so it is never used
    private static final By EMAIL_AND_PASSWORD_BUTTON = AppiumBy.accessibilityId("Email and Password");

    public WelcomePage(AndroidDriver driver, WebDriverWait wait) {
        super(driver, wait);
        // Waiting here also covers the splash screens before this page appears
        waitForVisible(EMAIL_AND_PASSWORD_BUTTON);
    }

    public EmailLoginPage openEmailLogin() {
        tap(EMAIL_AND_PASSWORD_BUTTON);
        return new EmailLoginPage(driver, wait);
    }
}