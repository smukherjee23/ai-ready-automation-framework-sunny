package com.sunny.framework.ui.pages;

import com.sunny.framework.core.driver.DriverManager;
import com.sunny.framework.core.utils.Waits;
import org.openqa.selenium.By;

import java.time.Duration;

public class HerokuLoginPage {
    private final By username = By.id("username");
    private final By password = By.id("password");
    private final By loginBtn = By.cssSelector("button[type='submit']");
    private final By flash = By.id("flash");

    public HerokuLoginPage open(String baseUrl) {
        DriverManager.get().navigate().to(baseUrl + "/login");
        return this;
    }

    public HerokuLoginPage loginAs(String user, String pass) {
        Waits.visible(username, Duration.ofSeconds(10)).sendKeys(user);
        DriverManager.get().findElement(password).sendKeys(pass);
        Waits.clickableAndClick(loginBtn, Duration.ofSeconds(10));
        return this;
    }

    public String flashMessage() {
        return Waits.visible(flash, Duration.ofSeconds(10)).getText();
    }
}
