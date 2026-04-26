package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;
import utils.DriverManager;
import java.time.Duration;

public class SecurityTest {

    WebDriver driver;
    String baseUrl = "https://practicetestautomation.com/practice-test-login/";

    @BeforeMethod
    public void setUp() {
        driver = DriverManager.getDriver();
        driver.get(baseUrl);
    }

    @AfterMethod
    public void tearDown() {
        DriverManager.quitDriver();
    }

    @Test(description = "SQL Injection should not bypass login")
    public void testSQLInjection() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("username")));
        WebElement password = driver.findElement(By.id("password"));
        WebElement loginBtn = driver.findElement(By.id("submit"));

        username.sendKeys("' OR '1'='1");
        password.sendKeys("' OR '1'='1");
        loginBtn.click();

        // Wait for page to respond
        wait.until(ExpectedConditions.or(
                ExpectedConditions.urlContains("logged-in-successfully"),
                ExpectedConditions.visibilityOfElementLocated(By.id("error"))
        ));

        String currentUrl = driver.getCurrentUrl();
        Assert.assertFalse(currentUrl.contains("logged-in-successfully"),
                "SECURITY FAIL: SQL Injection bypassed login!");

        WebElement error = driver.findElement(By.id("error"));
        Assert.assertTrue(error.isDisplayed(),
                "Error message should be displayed for invalid credentials");

        System.out.println("SQL Injection Test PASSED: Login correctly rejected");
    }

    @Test(description = "XSS payload should be sanitized")
    public void testXSSPrevention() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement username = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("username")));

        String xssPayload = "<script>alert('XSS')</script>";
        username.sendKeys(xssPayload);

        // Primary check: no JavaScript alert was triggered
        try {
            driver.switchTo().alert();
            Assert.fail("SECURITY FAIL: XSS alert was triggered!");
        } catch (org.openqa.selenium.NoAlertPresentException e) {
            System.out.println("XSS Test PASSED: No alert triggered - input was not executed as script");
        }

        // Secondary check: page title is still normal (not hijacked)
        Assert.assertTrue(driver.getTitle().toLowerCase().contains("practice"),
                "Page title should remain unchanged after XSS attempt");

        System.out.println("XSS Test PASSED: Page not compromised");
    }
}