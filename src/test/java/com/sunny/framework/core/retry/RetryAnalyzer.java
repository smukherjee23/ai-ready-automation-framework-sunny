package com.sunny.framework.core.retry;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {
    private int attempts = 0;
    private final int maxAttempts = Integer.parseInt(System.getProperty("retryCount", "0"));

    @Override
    public boolean retry(ITestResult result) {
        if (attempts < maxAttempts) {
            attempts++;
            return true;
        }
        return false;
    }
}
