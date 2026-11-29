package com.raghav.appium.tests;

import com.raghav.appium.base.BaseTest;
import com.raghav.appium.pages.NetworkAndInternetPage;
import com.raghav.appium.pages.SettingsHomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Verifies navigation from the Settings home screen to the "Network & internet" screen.
 */
public class SettingsNavigationTest extends BaseTest {

    @Test(groups = "regression")
    public void openNetworkAndInternetScreen() {
        NetworkAndInternetPage networkPage = new SettingsHomePage(driver, wait)
                .openNetworkAndInternet();

        Assert.assertTrue(networkPage.isAirplaneModeOptionVisible(),
                "'Airplane mode' is not visible, so the Network & internet screen did not open.");
    }
}