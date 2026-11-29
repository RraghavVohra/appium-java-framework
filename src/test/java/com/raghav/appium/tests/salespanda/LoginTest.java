package com.raghav.appium.tests.salespanda;

import com.raghav.appium.base.SalesPandaBaseTest;
import com.raghav.appium.pages.salespanda.HomePage;
import com.raghav.appium.pages.salespanda.WelcomePage;
import com.raghav.appium.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Verifies that a user can log in to SalesPanda with email and password.
 */
public class LoginTest extends SalesPandaBaseTest {

    @Test(groups = "smoke")
    public void userCanLogInWithEmailAndPassword() {
        HomePage homePage = new WelcomePage(driver, wait)
                .openEmailLogin()
                .loginAs(ConfigReader.getSecret("salespanda.test.email"),
                        ConfigReader.getSecret("salespanda.test.password"));

        Assert.assertTrue(homePage.isWelcomeMessageVisible(),
                "Welcome message not visible, so login did not reach the home screen.");
    }
}
