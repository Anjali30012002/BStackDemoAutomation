
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.Keys;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By usernameDropdown = By.id("username");
    private By passwordDropdown = By.id("password");
    private By loginButton = By.id("login-btn");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(25));
    }

    public void openLoginPage() {

        driver.get("https://bstackdemo.com/signin");

        wait.until(ExpectedConditions.urlContains("/signin"));

        wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.tagName("body")
                )
        );

        String pageTitle = driver.getTitle();

        String pageContent = driver.findElement(
                By.tagName("body")
        ).getText();

        System.out.println("Login Page URL: " + driver.getCurrentUrl());
        System.out.println("Login Page Title: " + pageTitle);

        if (pageTitle.contains("503") ||
                pageContent.contains("503 Service Temporarily Unavailable")) {

            throw new RuntimeException(
                    "Application server returned HTTP 503. Please retry later."
            );
        }

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        usernameDropdown
                )
        );

        System.out.println("Login page loaded successfully!");
    }


    public void selectUsername(String username) {

        // Open username dropdown
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.id("username")
                )
        ).click();

        // Select username using visible option text
        By usernameOption = By.xpath(
                "//div[normalize-space()='" + username + "']"
        );

        wait.until(
                ExpectedConditions.elementToBeClickable(usernameOption)
        ).click();

        System.out.println("Selected Username: " + username);
    }


    public void selectPassword(String password) {

        wait.until(
                ExpectedConditions.elementToBeClickable(passwordDropdown)
        ).click();

        By passwordOption = By.xpath(
                "//div[normalize-space()='" + password + "']"
        );

        wait.until(
                ExpectedConditions.elementToBeClickable(passwordOption)
        ).click();

        System.out.println("Selected Password successfully");
    }

    // Select a custom invalid username using the dropdown search input
    public void selectInvalidUsername(String username) {

        wait.until(
                ExpectedConditions.elementToBeClickable(usernameDropdown)
        ).click();

        By searchInput = By.cssSelector(
                "#username input, input[aria-label='Select username']"
        );

        WebElement input = wait.until(
                ExpectedConditions.visibilityOfElementLocated(searchInput)
        );

        input.sendKeys(username);

        System.out.println("Entered Custom Username: " + username);

        By createOption = By.xpath(
                "//*[contains(normalize-space(), 'Create') " +
                        "and contains(normalize-space(), '" + username + "')]"
        );

        wait.until(
                ExpectedConditions.elementToBeClickable(createOption)
        ).click();

        System.out.println(
                "Selected Create option for: " + username
        );
    }

    public void clickLogin() {

        wait.until(
                ExpectedConditions.elementToBeClickable(loginButton)
        ).click();

        System.out.println("Login button clicked!");
    }

    public void loginAs(String username, String password) {

        openLoginPage();

        selectUsername(username);

        selectPassword(password);

        clickLogin();
    }

    public void login() {

        loginAs("demouser", "testingisfun99");
    }
}
