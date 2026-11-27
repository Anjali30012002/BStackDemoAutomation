
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Shipping form locators
    private By firstNameInput = By.id("firstNameInput");
    private By lastNameInput = By.id("lastNameInput");
    private By addressInput = By.id("addressLine1Input");
    private By provinceInput = By.id("provinceInput");
    private By postalCodeInput = By.id("postCodeInput");
    private By submitButton = By.id("checkout-shipping-continue");

    // Order confirmation locator
    private By pageBody = By.tagName("body");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public boolean isCheckoutFormDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(firstNameInput)
        ).isDisplayed();
    }

    public void enterFirstName(String firstName) {
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(firstNameInput)
        );
        element.clear();
        element.sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(lastNameInput)
        );
        element.clear();
        element.sendKeys(lastName);
    }

    public void enterAddress(String address) {
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(addressInput)
        );
        element.clear();
        element.sendKeys(address);
    }

    public void enterProvince(String province) {
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(provinceInput)
        );
        element.clear();
        element.sendKeys(province);
    }

    public void enterPostalCode(String postalCode) {
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(postalCodeInput)
        );
        element.clear();
        element.sendKeys(postalCode);
    }

    public void fillShippingAddress(
            String firstName,
            String lastName,
            String address,
            String province,
            String postalCode
    ) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterAddress(address);
        enterProvince(province);
        enterPostalCode(postalCode);

        System.out.println("Shipping address form filled successfully!");
    }

    public void clickSubmit() {
        wait.until(
                ExpectedConditions.elementToBeClickable(submitButton)
        ).click();

        System.out.println("Submit button clicked!");
    }

    public boolean isOrderSuccessfullyPlaced() {

        wait.until(
                ExpectedConditions.urlContains("/confirmation")
        );

        String pageText = wait.until(
                ExpectedConditions.visibilityOfElementLocated(pageBody)
        ).getText();

        return driver.getCurrentUrl().contains("/confirmation")
                && pageText.contains(
                "Your Order has been successfully placed."
        )
                && pageText.contains("Your order number is");
    }

    public String getOrderConfirmationDetails() {
        wait.until(
                ExpectedConditions.urlContains("/confirmation")
        );

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(pageBody)
        ).getText();
    }
}
