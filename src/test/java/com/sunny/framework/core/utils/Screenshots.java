package com.sunny.framework.core.utils;

import com.sunny.framework.core.driver.DriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.nio.file.Files;
import java.nio.file.Path;

public final class Screenshots {
    private Screenshots() {}

    public static Path takePng(String name) {
        try {
            byte[] bytes = ((TakesScreenshot) DriverManager.get()).getScreenshotAs(OutputType.BYTES);
            Path out = Path.of("target", "screenshots");
            Files.createDirectories(out);
            Path file = out.resolve(name.replaceAll("[^a-zA-Z0-9-_\\.]", "_") + ".png");
            Files.write(file, bytes);
            return file;
        } catch (Exception e) {
            throw new RuntimeException("Failed to take screenshot", e);
        }
    }
}
