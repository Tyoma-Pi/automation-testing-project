package com.automation.web.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownPage extends BasePage {
    private final By dropdown = By.id("dropdown");

    public DropdownPage(WebDriver driver) {
        super(driver);
    }

    public void selectByVisibleText(String text) {
        new Select(driver.findElement(dropdown)).selectByVisibleText(text);
    }

    public String getSelectedText() {
        return new Select(driver.findElement(dropdown))
                .getFirstSelectedOption()
                .getText()
                .trim();
    }
}
