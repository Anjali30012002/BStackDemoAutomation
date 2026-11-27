
package tests;

import base.BaseTest;
import pages.LoginPage;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest extends BaseTest {

    // TC_001: Login with Valid Credentials
    @Test(priority = 1)
    public void verifyValidLogin() {

        System.out.println("==================================");
        System.out.println("Starting TC_001: Valid Login");
        System.out.println("==================================");

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login();

        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(15)
        );

        wait.until(
                ExpectedConditions.textToBePresentInElementLocated(
                        By.tagName("body"),
                        "Product(s) found"
                )
        );

        String pageContent = driver.findElement(
                By.tagName("body")
        ).getText();

        Assert.assertTrue(
                pageContent.contains("demouser"),
                "Valid login failed! User not displayed."
        );

        Assert.assertTrue(
                pageContent.contains("Product(s) found"),
                "Product listing was not displayed!"
        );

        System.out.println("TC_001: Valid Login PASSED");
        System.out.println("Logged-in User: demouser");
        System.out.println("==================================");
    }


    // TC_002: Login with Invalid Credentials
    @Test(priority = 2)
    public void verifyInvalidCredentials() {

        System.out.println("==================================");
        System.out.println("Starting TC_002: Login with Invalid Credentials");
        System.out.println("==================================");

        LoginPage loginPage = new LoginPage(driver);

        loginPage.openLoginPage();

        // Enter and select custom invalid username
        loginPage.selectInvalidUsername("invalid user");

        // Select existing password
        loginPage.selectPassword("testingisfun99");

        // Click Login
        loginPage.clickLogin();

        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(15)
        );

        boolean errorDisplayed = wait.until(
                ExpectedConditions.textToBePresentInElementLocated(
                        By.tagName("body"),
                        "Invalid Username"
                )
        );

        Assert.assertTrue(
                errorDisplayed,
                "Invalid Username message was not displayed!"
        );

        String pageContent = driver.findElement(
                By.tagName("body")
        ).getText();

        Assert.assertTrue(
                pageContent.contains("Invalid Username"),
                "Expected Invalid Username message is incorrect!"
        );

        Assert.assertTrue(
                driver.getCurrentUrl().contains("/signin"),
                "User should remain on the login page!"
        );

        System.out.println("TC_002: Invalid Credentials PASSED");
        System.out.println("Verified Message: Invalid Username");
        System.out.println("==================================");
    }


    // Supplementary Test: Locked User Login
    @Test(priority = 3)
    public void verifyLockedUserLogin() {

        System.out.println("==================================");
        System.out.println("Supplementary Test: Locked User Login");
        System.out.println("==================================");

        LoginPage loginPage = new LoginPage(driver);

        loginPage.loginAs(
                "locked_user",
                "testingisfun99"
        );

        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(15)
        );

        boolean errorDisplayed = wait.until(
                ExpectedConditions.textToBePresentInElementLocated(
                        By.tagName("body"),
                        "Your account has been locked."
                )
        );

        Assert.assertTrue(
                errorDisplayed,
                "Expected locked account error message was not displayed!"
        );

        String pageContent = driver.findElement(
                By.tagName("body")
        ).getText();

        Assert.assertTrue(
                pageContent.contains("Your account has been locked."),
                "Locked account error message is incorrect!"
        );

        Assert.assertTrue(
                driver.getCurrentUrl().contains("/signin"),
                "Locked user should remain on the login page!"
        );

        System.out.println("Supplementary Test: Locked User Login PASSED");
        System.out.println("Verified Message: Your account has been locked.");
        System.out.println("==================================");
    }


    // TC_003: Login with Empty Username/Password
    @Test(priority = 4)
    public void verifyEmptyLogin() {

        System.out.println("==================================");
        System.out.println("Starting TC_003: Empty Login Validation");
        System.out.println("==================================");

        LoginPage loginPage = new LoginPage(driver);

        loginPage.openLoginPage();

        // Click login without selecting username or password
        loginPage.clickLogin();

        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(15)
        );

        boolean errorDisplayed = wait.until(
                ExpectedConditions.textToBePresentInElementLocated(
                        By.tagName("body"),
                        "Invalid Username"
                )
        );

        Assert.assertTrue(
                errorDisplayed,
                "Invalid Username message was not displayed!"
        );

        String pageContent = driver.findElement(
                By.tagName("body")
        ).getText();

        Assert.assertTrue(
                pageContent.contains("Invalid Username"),
                "Expected Invalid Username message is incorrect!"
        );

        Assert.assertTrue(
                driver.getCurrentUrl().contains("/signin"),
                "User should remain on the login page!"
        );

        System.out.println("TC_003: Empty Login Validation PASSED");
        System.out.println("Verified Message: Invalid Username");
        System.out.println("==================================");
    }
}
