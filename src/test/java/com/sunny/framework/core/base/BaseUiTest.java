package com.sunny.framework.core.base;

import com.sunny.framework.config.ConfigLoader;
import com.sunny.framework.config.FrameworkConfig;
import com.sunny.framework.core.driver.DriverFactory;
import com.sunny.framework.core.driver.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public abstract class BaseUiTest {
    protected FrameworkConfig cfg;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        cfg = ConfigLoader.load();
        WebDriver driver = DriverFactory.createDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(0));
        DriverManager.set(driver);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverManager.quit();
    }
}
