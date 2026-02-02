package com.automation.web.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage open(String baseUrl) {
        driver.get(baseUrl);
        return this;
    }

    public void openSection(String linkText) {
        driver.findElement(By.linkText(linkText)).click();
    }
}
