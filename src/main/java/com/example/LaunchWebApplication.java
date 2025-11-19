package com.example;

import java.time.Duration;
import java.util.List;

import org.apache.hc.client5.http.entity.mime.Header;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import static com.utils.LoggerUtils.Log;
import com.utils.WaitUtils;

public class LaunchWebApplication {

	WebDriver driver;

	@FindBy(xpath = "//div[@class='et_pb_heading_container']//h1[text()='Push Higher Quality Software To Market Faster']")
	private WebElement loginCheckTxt;

	@FindBy(xpath = "//div[@class='et_pb_menu__menu']//li[@id='menu-item-218225']")
	private WebElement educationDrpDwn;

	@FindBy(xpath = "//div[@class='et_pb_menu__menu']//li[@id='menu-item-218225']//following::ul[@class='sub-menu']//li")
	private List<WebElement> educationDrpDwnList;

	@FindBy(xpath = "//header//h2[text()='Complete Selenium WebDriver with Java Bootcamp']")
	private WebElement coursePageCheckTxt;

	@FindBy(xpath = "//li//a[contains(text(),'Sign In')]")
	private WebElement SignIn;

	@FindBy(css = "input[id='user[email]']")
	private WebElement EmailField;

	@FindBy(css = "input[id='user[password]']")
	private WebElement PasswordField;

	@FindBy(css = "button[type='submit']")
	private WebElement SubmitButton;

	@FindBy(xpath = "//h2[contains(text(),'Products')]")
	private WebElement ProductTxt;

	public LaunchWebApplication(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public boolean loginVerification(String UserName) {
		try {
			String expectedText = "Push Higher Quality Software To Market Faster";
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement txtVerification = wait.until(ExpectedConditions.visibilityOf(loginCheckTxt));
			Log("I want to take screenshot: ", driver);
			Log("Data Successfully fetching from the excel sheet: " + UserName);
			if (txtVerification.isDisplayed()) {
				String actualText = txtVerification.getText();
				System.out.println("[INFO] Login verification text found: " + actualText);

				if (actualText.equals(expectedText)) {
					System.out.println("[PASS] Login text matches expected value.");
					return true;
				} else {
					System.out.println(
							"[FAIL] Login text mismatch. Expected: " + expectedText + ", Found: " + actualText);

				}
			} else {
				System.out.println("[ERROR] Login verification text is not displayed.");
			}
		} catch (Exception e) {
			System.out.println(
					"[EXCEPTION] Element not found or exception occurred in loginVerification(): " + e.getMessage());
		}

		return false;
	}

	public boolean selectEducationCourse(String courseName, String coursePageVerification) {
		try {
			System.out.println("[INFO] Moving to Education dropdown...");
			Actions actions = new Actions(driver);
			actions.moveToElement(educationDrpDwn).perform();

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOf(educationDrpDwnList.get(0)));
			System.out.println("[INFO] Dropdown list is visible.");

			Assert.assertFalse(educationDrpDwnList.isEmpty(), "Dropdown list is empty.");
			System.out.println("[INFO] Dropdown list is not empty. Total items: " + educationDrpDwnList.size());

			boolean courseFound = false;

			for (WebElement course : educationDrpDwnList) {
				String courseText = course.getText().trim();
				System.out.println("[INFO] Checking course: " + courseText);

				if (courseText.equalsIgnoreCase(courseName)) {
					System.out.println("[INFO] Course matched: " + courseText + ". Clicking on it...");
					courseFound = true;
					Log("Course Name DropDown ", driver);
					course.click();
					break;
				}
			}

			Assert.assertTrue(courseFound, "Course '" + courseName + "' not found in dropdown.");

			wait.until(ExpectedConditions.visibilityOf(coursePageCheckTxt));
			System.out.println("[INFO] Course page loaded. Verifying text...");

			String actualText = coursePageCheckTxt.getText().trim();
			System.out.println("[INFO] Course Page Text: [" + actualText + "]");
			System.out.println("[INFO] Expected Page Text: [" + coursePageVerification + "]");

			try {
				Assert.assertEquals(actualText, coursePageVerification,
						"Verification failed. Expected: " + coursePageVerification + ", Found: " + actualText);
				System.out.println("[PASS] Course page verification successful.");
			} catch (AssertionError ae) {
				System.out.println("[ASSERTION FAILED] Verification failed. Expected: [" + coursePageVerification
						+ "], Found: [" + actualText + "]");
				throw ae;
			}

			return true;

		} catch (Exception e) {
			System.out.println(
					"[EXCEPTION] Exception occurred: " + e.getClass().getSimpleName() + " - " + e.getMessage());
			Assert.fail("Exception occurred while selecting course: " + e.getMessage());
		}

		System.out.println("[INFO] Method returning false.");
		return false;
	}

	public void login() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		try {

			wait.until(ExpectedConditions.elementToBeClickable(SignIn)).click();
			WaitUtils.waitForPageLoad(driver);
			wait.until(ExpectedConditions.visibilityOf(EmailField)).sendKeys("dilipraj292001@gmail.com");
			wait.until(ExpectedConditions.visibilityOf(PasswordField)).sendKeys("Praise@1234");
			wait.until(ExpectedConditions.elementToBeClickable(SubmitButton)).click();
			WaitUtils.waitForPageLoad(driver);
			wait.until(ExpectedConditions.visibilityOf(ProductTxt));

			String actualUrl = driver.getCurrentUrl();
			Assert.assertTrue(actualUrl.contains("/collections"), "Login failed! URL mismatch.");

		} catch (Exception e) {
			Log("Exception during login: " + e.getMessage(), driver);
			Assert.fail("Login test failed due to exception.");
		}
	}

}
