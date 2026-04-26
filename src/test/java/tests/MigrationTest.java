package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import utils.DriverManager;

public class MigrationTest {

    WebDriver driver;

    // Simulate migration: two environments
    String localEnv  = "https://practicetestautomation.com/practice-test-login/";
    String cloudEnv  = "https://practicetestautomation.com/practice-test-login/";
    // In real migration: localEnv = old server URL, cloudEnv = new server URL

    @BeforeMethod
    public void setUp() {
        driver = DriverManager.getDriver();
    }

    @AfterMethod
    public void tearDown() {
        DriverManager.quitDriver();
    }

    @Test(description = "Verify login page loads on original environment")
    public void testLocalEnvLoad() {
        driver.get(localEnv);
        Assert.assertTrue(driver.getTitle().toLowerCase().contains("practice"),
                "Title mismatch on original environment");
        Assert.assertTrue(
                driver.findElement(By.id("username")).isDisplayed(),
                "Username field not found on original environment");
        System.out.println("Migration Test - Original Env: PASSED");
    }

    @Test(description = "Verify login page loads on new cloud environment")
    public void testCloudEnvLoad() {
        driver.get(cloudEnv);
        Assert.assertTrue(driver.getTitle().toLowerCase().contains("practice"),
                "Title mismatch on cloud/migrated environment");
        Assert.assertTrue(
                driver.findElement(By.id("submit")).isDisplayed(),
                "Login button not found on cloud/migrated environment");
        System.out.println("Migration Test - Cloud Env: PASSED");
    }
}
