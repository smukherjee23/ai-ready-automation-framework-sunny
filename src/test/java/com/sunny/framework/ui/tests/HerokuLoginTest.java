package com.sunny.framework.ui.tests;

import com.sunny.framework.core.base.BaseUiTest;
import com.sunny.framework.core.retry.RetryAnalyzer;
import com.sunny.framework.ui.pages.HerokuLoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HerokuLoginTest extends BaseUiTest {

    @Test(retryAnalyzer = RetryAnalyzer.class)
    public void validateLoginFailsWithInvalidCredentials() {
        String msg = new HerokuLoginPage()
                .open(cfg.baseUrlUi())
                .loginAs("tomsmith", "wrong-password")
                .flashMessage();

        Assert.assertTrue(msg.contains("Your password is invalid!"),
                "Expected invalid password message. Actual: " + msg);
    }
}
