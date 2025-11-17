package com.utils;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportListener implements ITestListener {

	private static ExtentReports extent;
	public static ExtentTest test;
	private static ThreadLocal<ExtentTest> extentTestThread = new ThreadLocal<>();

	@Override
	public void onStart(ITestContext context) {

		String folderPath = System.getProperty("user.dir") + File.separator + "target" + File.separator
				+ "ExtentReports";
		new File(folderPath).mkdirs();

		String timestamp = new SimpleDateFormat("yyyy-MM-dd  HH.mm.ss").format(new Date());
		String reportPath = folderPath + File.separator + "ExtentReport_" + timestamp + ".html";

		ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
		sparkReporter.config().setDocumentTitle("Automation Test Report");
		sparkReporter.config().setReportName("Selenium Test Results");
		sparkReporter.config().setTheme(Theme.STANDARD);

		extent = new ExtentReports();
		extent.attachReporter(sparkReporter);
		extent.setSystemInfo("Tester", "Dilip Raj Ponnusamy");
		extent.setSystemInfo("Environment", "QA");
		extent.setSystemInfo("OS", System.getProperty("os.name"));
		extent.setSystemInfo("Java Version", System.getProperty("java.version"));
	}

	@Override
	public void onTestStart(ITestResult result) {
		String testName = result.getMethod().getMethodName() + " (" + result.getTestClass().getName() + ")";
		test = extent.createTest(testName);
		extentTestThread.set(test);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		extentTestThread.get().log(Status.PASS, "Test Passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		extentTestThread.get().log(Status.FAIL, "Test Failed");
		extentTestThread.get().log(Status.FAIL, result.getThrowable());
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		extentTestThread.get().log(Status.SKIP, "Test Skipped: " + result.getThrowable());
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("✅ Flushing Extent Report...");
		extent.flush();
	}

	// Getter for ExtentTest (used by LoggerUtils)
	public static ExtentTest getExtentTest() {
		return extentTestThread.get();
	}
}
