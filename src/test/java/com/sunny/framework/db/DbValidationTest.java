package com.sunny.framework.db;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.sql.Connection;

public class DbValidationTest {

    @Test
    public void verifyUserRecordInsertedWithActiveStatus() {
        try (Connection c = DbUtils.h2Connection()) {
            DbUtils.execute(c, "CREATE TABLE IF NOT EXISTS users (id INT PRIMARY KEY, name VARCHAR(50), status VARCHAR(20));");
            DbUtils.execute(c, "MERGE INTO users KEY(id) VALUES (1, 'Sunny', 'ACTIVE');");

            int cnt = DbUtils.count(c, "SELECT COUNT(*) FROM users WHERE id=1 AND status='ACTIVE';");
            Assert.assertEquals(cnt, 1, "Expected exactly one ACTIVE user record.");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
