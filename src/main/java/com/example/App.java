package com.example;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import com.utils.ConfigReader;

import io.github.bonigarcia.wdm.WebDriverManager;

public class App {
	protected WebDriver driver;

	@BeforeClass
	public void setUp() throws IOException {
		ConfigReader.loadConfig();
		String browser = ConfigReader.getProperty("Browser");

		if (browser.equalsIgnoreCase("chrome")) {
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
		} else if (browser.equalsIgnoreCase("edge")) {
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
		} else {
			throw new IllegalArgumentException("Invalid browser name in config: " + browser);
		}

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	public void openURL() throws IOException {
		ConfigReader.loadConfig();
		String url = ConfigReader.getProperty("BaseURL");
		driver.get(url);
	}

	@AfterClass
	public void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}

}
