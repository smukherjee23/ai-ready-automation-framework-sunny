package com.sunny.framework.core.listeners;

import com.sunny.framework.core.utils.Screenshots;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.nio.file.Path;

public class TestListener implements ITestListener {
    private static final Logger log = LoggerFactory.getLogger(TestListener.class);

    @Override
    public void onTestFailure(ITestResult result) {
        log.error("TEST FAILED: {}.{}", result.getTestClass().getName(), result.getMethod().getMethodName());
        try {
            Path p = Screenshots.takePng(result.getMethod().getMethodName());
            log.info("Screenshot saved: {}", p.toAbsolutePath());
        } catch (Exception ignored) {}
    }

    @Override
    public void onStart(ITestContext context) {
        log.info("Suite started: {}", context.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        log.info("Suite finished: {}", context.getName());
    }
}
