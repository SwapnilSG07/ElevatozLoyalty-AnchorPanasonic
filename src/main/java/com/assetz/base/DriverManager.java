package com.assetz.base;

import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.remote.DesiredCapabilities;

import com.assetz.utils.AppUtil;

import io.appium.java_client.android.AndroidDriver;

public class DriverManager {

	private static AndroidDriver driver;

	public static void initDriver() {

		try {

			AppUtil.loadConfig();
			AppUtil.startAppiumServer();

			DesiredCapabilities caps = new DesiredCapabilities();

			caps.setCapability("platformName", AppUtil.getConfig("platformName"));
			caps.setCapability("deviceName", AppUtil.getConfig("deviceName"));
			caps.setCapability("automationName", AppUtil.getConfig("automationName"));

			caps.setCapability("app", AppUtil.getConfig("appPath"));

			caps.setCapability("autoGrantPermissions", true);
			caps.setCapability("noReset", Boolean.parseBoolean(AppUtil.getConfig("noReset")));
			caps.setCapability("fullReset", false);

			driver = new AndroidDriver(new URL(AppUtil.getServerUrl()), caps);

			driver.manage().timeouts()
					.implicitlyWait(Duration.ofSeconds(Long.parseLong(AppUtil.getConfig("implicit.wait"))));

		} catch (Exception e) {
			throw new RuntimeException("Failed to initialize driver", e);
		}
	}

	public static AndroidDriver getDriver() {
		return driver;
	}

	public static void quitDriver() {

//		if (driver != null) {
//
//			driver.quit();
//			driver = null;
//		}

		AppUtil.stopAppiumServer();
	}
}
