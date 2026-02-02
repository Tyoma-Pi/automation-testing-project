package com.automation.mobile.screens;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ArticleScreen extends BaseScreen {
    private final By title = AppiumBy.id("org.wikipedia:id/view_page_title_text");

    public ArticleScreen(AppiumDriver driver) {
        super(driver);
    }

    public String getTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(title)).getText().trim();
    }
}
