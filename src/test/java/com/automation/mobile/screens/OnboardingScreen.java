package com.automation.mobile.screens;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.NoSuchElementException;

public class OnboardingScreen extends BaseScreen {
    public OnboardingScreen(AppiumDriver driver) {
        super(driver);
    }

    public void dismissIfPresent() {
        try {
            driver.findElement(AppiumBy.id("org.wikipedia:id/fragment_onboarding_skip_button")).click();
        } catch (NoSuchElementException ignored) {
        }
    }
}
