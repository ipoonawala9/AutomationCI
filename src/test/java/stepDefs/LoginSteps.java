package stepDefs;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import utils.DriverManager;

public class LoginSteps {

    WebDriver driver;
    String url = "https://practicetestautomation.com/practice-test-login/";

    @Before
    public void setup() {
        driver = DriverManager.getDriver();
        driver.get(url);
    }

    @After
    public void teardown() {
        DriverManager.quitDriver();
    }

    @Given("the user is on the login page")
    public void userOnLoginPage() {
        Assert.assertTrue(driver.getTitle().contains("Practice"));
    }

    @When("the user enters username {string} and password {string}")
    public void enterCredentials(String user, String pass) {
        driver.findElement(By.id("username")).sendKeys(user);
        driver.findElement(By.id("password")).sendKeys(pass);
    }

    @When("the user clicks the login button")
    public void clickLogin() {
        driver.findElement(By.id("submit")).click();
    }

    @Then("the user should be redirected to the success page")
    public void verifySuccessPage() {
        Assert.assertTrue(driver.getCurrentUrl().contains("logged-in-successfully"));
    }

    @Then("an error message should be displayed")
    public void verifyErrorMessage() {
        Assert.assertTrue(driver.findElement(By.id("error")).isDisplayed());
    }

    @Then("the URL should not contain {string}")
    public void verifyUrlNotContain(String text) {
        Assert.assertFalse(driver.getCurrentUrl().contains(text));
    }

    @When("the user enters {string} in the {word} field")
    public void enterInField(String payload, String field) {
        driver.findElement(By.id(field)).sendKeys(payload);
    }

    @Then("no JavaScript alert should be triggered")
    public void verifyNoAlert() {
        try {
            driver.switchTo().alert();
            Assert.fail("XSS Alert was triggered!");
        } catch (org.openqa.selenium.NoAlertPresentException e) {
            System.out.println("No XSS alert: PASSED");
        }
    }
}
