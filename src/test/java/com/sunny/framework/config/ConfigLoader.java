package com.sunny.framework.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigLoader {
    private static final Logger log = LoggerFactory.getLogger(ConfigLoader.class);

    private ConfigLoader() {}

    public static FrameworkConfig load() {
        String env = System.getProperty("env", "local").trim().toLowerCase();
        String path = "config/" + env + ".properties";

        Properties p = new Properties();
        try (InputStream is = ConfigLoader.class.getClassLoader().getResourceAsStream(path)) {
            if (is == null) throw new IllegalStateException("Config file not found: " + path);
            p.load(is);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config: " + path, e);
        }

        FrameworkConfig cfg = new FrameworkConfig(
                require(p, "baseUrlUi"),
                require(p, "baseUrlApi")
        );
        log.info("Loaded config env='{}' ui='{}' api='{}'", env, cfg.baseUrlUi(), cfg.baseUrlApi());
        return cfg;
    }

    private static String require(Properties p, String key) {
        String v = p.getProperty(key);
        if (v == null || v.isBlank()) throw new IllegalStateException("Missing property: " + key);
        return v.trim();
    }
}
