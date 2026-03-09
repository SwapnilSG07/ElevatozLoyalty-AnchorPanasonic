package com.assetz.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.JavascriptExecutor;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import io.appium.java_client.service.local.flags.GeneralServerFlag;

public class AppUtil {

	private static Properties configProp = new Properties();
	private static Properties userProp = new Properties();
	private static AppiumDriverLocalService service;
	private AndroidDriver driver;

	// ================= CONFIG =================

	public static void loadConfig() {

		try (FileInputStream fis = new FileInputStream("src/main/resources/config/config.properties")) {

			configProp.clear();
			configProp.load(fis);

		} catch (IOException e) {
			throw new RuntimeException("Config load failed", e);
		}
	}

	public static void loadUser(String userRole) {

		try (FileInputStream fis = new FileInputStream("src/main/resources/users/" + userRole + ".properties")) {

			userProp.clear();
			userProp.load(fis);

		} catch (IOException e) {
			throw new RuntimeException("User file load failed", e);
		}
	}

	// ================= APPIUM SERVER =================

	public static void startAppiumServer() {

		if (service != null && service.isRunning()) {
			return;
		}

		try {

			String nodePath = getConfig("nodePath");
			String appiumPath = getConfig("appiumPath");
			String port = getConfig("appiumPort");

			service = new AppiumServiceBuilder()

					.usingDriverExecutable(new File(nodePath)).withAppiumJS(new File(appiumPath))
					.usingPort(Integer.parseInt(port)).withArgument(GeneralServerFlag.SESSION_OVERRIDE)
					.withArgument(GeneralServerFlag.LOG_LEVEL, "error").build();

			service.start();

			System.out.println("Appium Started → " + service.getUrl());

		} catch (Exception e) {
			throw new RuntimeException("Appium Server failed to start", e);
		}
	}

	public static void stopAppiumServer() {

		if (service != null && service.isRunning()) {
			service.stop();
			service = null;
			System.out.println("Appium Server Stopped");
		}
	}

	public static String getServerUrl() {

		if (service == null || !service.isRunning()) {
			throw new RuntimeException("Appium server is not running");
		}

		return service.getUrl().toString();
	}

	// ================= SCREENSHOT =================

	public static void takeScreenshot(AppiumDriver driver, String fileName) {

		try {

			File src = driver.getScreenshotAs(org.openqa.selenium.OutputType.FILE);

			File dest = new File("screenshots/" + fileName);

			dest.getParentFile().mkdirs(); // create folder if not exists

			org.apache.commons.io.FileUtils.copyFile(src, dest);

			System.out.println("Screenshot saved: " + dest.getAbsolutePath());

		} catch (Exception e) {
			System.out.println("Screenshot capture failed: " + e.getMessage());
		}
	}

	// ================= PROPERTY =================

	public static String getConfig(String key) {
		return configProp.getProperty(key);
	}

	public static String getUserProperty(String key) {
		return userProp.getProperty(key);
	}

	public void scrollToEndAction() {

		boolean canScrollMore;
		do {
			canScrollMore = (Boolean) ((JavascriptExecutor) driver).executeScript("mobile: scrollGesture", ImmutableMap
					.of("left", 100, "top", 100, "width", 200, "height", 200, "direction", "down", "percent", 3.0));

		} while (canScrollMore);

	}

}
