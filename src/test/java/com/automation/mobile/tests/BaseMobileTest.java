package com.automation.mobile.tests;

import com.automation.config.TestConfig;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import java.net.URL;
import java.time.Duration;

public class BaseMobileTest {
    protected AndroidDriver driver;

    @BeforeClass(alwaysRun = true)
    public void setUp() throws Exception {
        UiAutomator2Options options = new UiAutomator2Options();

        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setDeviceName(TestConfig.get("android.deviceName", "Android Emulator"));

        String platformVersion = TestConfig.get("android.platformVersion");
        if (platformVersion != null) options.setPlatformVersion(platformVersion);

        String apkPath = TestConfig.get("android.app");
        if (apkPath != null && !apkPath.trim().isEmpty()) {
            options.setApp(apkPath);
        } else {
            options.setAppPackage(TestConfig.get("android.appPackage", "org.wikipedia"));
            options.setAppActivity(TestConfig.get("android.appActivity", "org.wikipedia.main.MainActivity"));
        }

        options.setNoReset(TestConfig.getBoolean("android.noReset", true));
        options.autoGrantPermissions();
        options.setNewCommandTimeout(Duration.ofSeconds(120));

        driver = new AndroidDriver(new URL(TestConfig.get("appium.serverUrl", "http://127.0.0.1:4723")), options);
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
