package com.example;

import org.testng.Assert;
import org.testng.annotations.Test;
import java.io.File;
import java.net.URL;
import java.util.Map;
import com.utils.ExcelUtils;
import com.utils.ExtentReportListener;
import com.utils.ConfigReader;

public class AppTest extends App {

	@Test
	public void locationSearchTest() throws Exception {

		// Access Excel file from resources folder
		URL resource = getClass().getClassLoader().getResource("LoginTestData.xlsx");
		if (resource == null) {
			throw new RuntimeException("Excel file not found in resources folder!");
		}
		String excelPath = new File(resource.toURI()).getAbsolutePath();

		String sheetName = "LoginSheet";

		// Pass the test method name explicitly
		Map<String, String> testData = ExcelUtils.getDataForTest(excelPath, sheetName, "locationSearchTest");
		openURL();
		LaunchWebApplication launch = new LaunchWebApplication(driver);
		launch.loginVerification(testData.get("UserName"));
		launch.selectEducationCourse("Selenium Java", testData.get("ExpectedResult"));
		launch.login();
		
	


		
	}

}
