package com.automation.web.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class HoversPage extends BasePage {
    private final By firstFigure = By.cssSelector(".figure:nth-of-type(1)");
    private final By firstCaption = By.cssSelector(".figure:nth-of-type(1) .figcaption");

    public HoversPage(WebDriver driver) {
        super(driver);
    }

    public void hoverFirstFigure() {
        WebElement el = driver.findElement(firstFigure);
        new Actions(driver).moveToElement(el).perform();
    }

    public boolean firstCaptionDisplayed() {
        return driver.findElement(firstCaption).isDisplayed();
    }

    public String firstCaptionText() {
        return driver.findElement(firstCaption).getText();
    }
}
