
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CartPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Cart locators
    private By cartIcon = By.cssSelector(".bag");
    private By cartCount = By.cssSelector(".bag__quantity");

    // Correct locator confirmed from actual application HTML
    private By cartItems = By.cssSelector(
            ".float-cart__shelf-container .shelf-item"
    );

    private By removeButtons = By.cssSelector(".shelf-item__del");
    private By cartFooter = By.cssSelector(".float-cart__footer");

    private By actionButton = By.cssSelector(
            ".float-cart__footer .buy-btn"
    );

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Open cart drawer
    public void openCartDrawer() {

        System.out.println("\n[ACTION] Opening cart drawer...");

        wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(cartFooter));

        System.out.println("[PASS] Cart drawer opened successfully.");
    }

    // Get cart count
    public int getCartCount() {

        List<WebElement> counters = driver.findElements(cartCount);

        if (counters.isEmpty()) {
            return 0;
        }

        String countText = counters.get(0).getText().trim();

        if (countText.isEmpty()) {
            return 0;
        }

        return Integer.parseInt(countText);
    }

    // Get actual number of cart items
    public int getCartItemsCount() {

        return driver.findElements(cartItems).size();
    }

    // Verify cart is not empty
    public boolean isCartNotEmpty() {

        return getCartCount() > 0;
    }

    // Print cart details
    public void printCartDetails() {

        System.out.println("\n--------------------------------------------------");
        System.out.println("                 CART DETAILS");
        System.out.println("--------------------------------------------------");

        int count = getCartCount();

        System.out.println("Cart Quantity       : " + count);

        List<WebElement> items = driver.findElements(cartItems);

        System.out.println("Products in Cart    : " + items.size());

        for (int i = 0; i < items.size(); i++) {

            WebElement item = items.get(i);

            String productName = item.findElement(
                    By.cssSelector(".shelf-item__details .title")
            ).getText();

            String productDescription = item.findElement(
                    By.cssSelector(".shelf-item__details .desc")
            ).getText().replace("\n", " | ");

            String price = item.findElement(
                    By.cssSelector(".shelf-item__price p")
            ).getText();

            System.out.println("\nProduct " + (i + 1));
            System.out.println("Name                : " + productName);
            System.out.println("Details             : " + productDescription);
            System.out.println("Price               : " + price);
        }

        System.out.println("--------------------------------------------------");
    }

    // Remove first cart item
    public void removeFirstCartItem() {

        int initialCount = getCartCount();

        System.out.println("\n[ACTION] Removing first product from cart...");
        System.out.println("Cart Count Before Removal : " + initialCount);

        List<WebElement> buttons = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(removeButtons)
        );

        if (buttons.isEmpty()) {
            throw new RuntimeException("No product available to remove!");
        }

        buttons.get(0).click();

        wait.until(driver -> getCartCount() == initialCount - 1);

        System.out.println("[PASS] First cart item removed successfully.");
        System.out.println("Cart Count After Removal  : " + getCartCount());
    }

    // Verify Continue Shopping button
    public boolean isContinueShoppingButtonDisplayed() {

        List<WebElement> buttons = driver.findElements(actionButton);

        for (WebElement button : buttons) {

            if (button.isDisplayed() &&
                    button.getText().trim().equalsIgnoreCase("CONTINUE SHOPPING")) {

                return true;
            }
        }

        return false;
    }

    // Verify Checkout button
    public boolean isCheckoutButtonDisplayed() {

        List<WebElement> buttons = driver.findElements(actionButton);

        for (WebElement button : buttons) {

            if (button.isDisplayed() &&
                    button.getText().trim().equalsIgnoreCase("CHECKOUT")) {

                return true;
            }
        }

        return false;
    }

    // Click Checkout
    public void clickCheckout() {

        wait.until(ExpectedConditions.elementToBeClickable(actionButton)).click();

        System.out.println("[PASS] Checkout button clicked successfully.");
    }
}
