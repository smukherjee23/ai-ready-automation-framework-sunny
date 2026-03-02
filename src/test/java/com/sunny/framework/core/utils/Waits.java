package com.sunny.framework.core.utils;

import com.sunny.framework.core.driver.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public final class Waits {
    private Waits() {}

    public static WebElement visible(By locator, Duration timeout) {
        return new WebDriverWait(DriverManager.get(), timeout)
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static void clickableAndClick(By locator, Duration timeout) {
        new WebDriverWait(DriverManager.get(), timeout)
                .until(ExpectedConditions.elementToBeClickable(locator))
                .click();
    }
}
