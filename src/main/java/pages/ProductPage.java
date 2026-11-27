
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.Select;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class ProductPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Product listing locators
    private By pageBody = By.tagName("body");
    private By productNames = By.cssSelector(".shelf-item__title");
    private By productPrices = By.cssSelector(".shelf-item__price");

    // Product sorting dropdown
    private By sortDropdown = By.cssSelector("div.sort select");
    private By addToCartButtons = By.xpath(
            "//div[contains(@class,'shelf-item')]//div[contains(@class,'shelf-item__buy-btn')]"
    );

    // Cart count locator
    private By cartCount = By.cssSelector(".bag__quantity");

    // Constructor
    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Verify product listing

    public boolean isProductListingDisplayed() {
        try {
            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(productNames)
            );

            return !driver.findElements(productNames).isEmpty()
                    && !driver.findElements(addToCartButtons).isEmpty();

        } catch (Exception e) {
            System.out.println(
                    "Product listing verification failed: " + e.getMessage()
            );
            return false;
        }
    }


    // Get product names
    public List<String> getProductNames() {

        List<String> names = new ArrayList<>();

        List<WebElement> products = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(productNames)
        );

        for (WebElement product : products) {
            names.add(product.getText());
        }

        return names;
    }

    // Get product prices

    public List<String> getProductPrices() {

        List<String> prices = new ArrayList<>();

        List<WebElement> elements = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        By.cssSelector(".shelf-item__price")
                )
        );

        for (WebElement element : elements) {

            String priceText = element.getText();

            // Extract only the first price, excluding EMI details
            String actualPrice = priceText.split("\\n")[0]
                    .replace("$", "")
                    .trim();

            prices.add(actualPrice);
        }

        return prices;
    }

    // Sort products from lowest to highest price

    public void sortByLowestPrice() {

        List<String> originalPrices = getProductPrices();

        WebElement dropdown = wait.until(
                ExpectedConditions.elementToBeClickable(sortDropdown)
        );

        Select select = new Select(dropdown);
        select.selectByValue("lowestprice");

        wait.until(driver -> {
            List<String> currentPrices = getProductPrices();

            return !currentPrices.equals(originalPrices)
                    && arePricesSortedAscending();
        });

        System.out.println("Products sorted: Lowest to highest price");
    }


    // Sort products from highest to lowest price

    public void sortByHighestPrice() {

        List<String> originalPrices = getProductPrices();

        WebElement dropdown = wait.until(
                ExpectedConditions.elementToBeClickable(sortDropdown)
        );

        Select select = new Select(dropdown);
        select.selectByValue("highestprice");

        wait.until(driver -> {
            List<String> currentPrices = getProductPrices();

            return !currentPrices.equals(originalPrices)
                    && arePricesSortedDescending();
        });

        System.out.println("Products sorted: Highest to lowest price");
    }



    // Verify prices are sorted in ascending order
    public boolean arePricesSortedAscending() {

        List<String> prices = getProductPrices();

        for (int i = 0; i < prices.size() - 1; i++) {

            double currentPrice = Double.parseDouble(prices.get(i));
            double nextPrice = Double.parseDouble(prices.get(i + 1));

            if (currentPrice > nextPrice) {
                return false;
            }
        }

        return true;
    }

    // Verify prices are sorted in descending order
    public boolean arePricesSortedDescending() {

        List<String> prices = getProductPrices();

        for (int i = 0; i < prices.size() - 1; i++) {

            double currentPrice = Double.parseDouble(prices.get(i));
            double nextPrice = Double.parseDouble(prices.get(i + 1));

            if (currentPrice < nextPrice) {
                return false;
            }
        }

        return true;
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

    // Add first product to cart
    public void addFirstProductToCart() {

        int initialCount = getCartCount();

        List<WebElement> buttons = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(addToCartButtons)
        );

        if (buttons.isEmpty()) {
            throw new RuntimeException("No products available to add!");
        }

        buttons.get(0).click();

        wait.until(driver -> getCartCount() > initialCount);

        System.out.println("First product added to cart successfully!");
        System.out.println("Cart Count After Adding: " + getCartCount());
    }

    // Add multiple products to cart
    public void addMultipleProductsToCart(int numberOfProducts) {

        int initialCount = getCartCount();

        List<WebElement> buttons = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(addToCartButtons)
        );

        if (numberOfProducts <= 0) {
            throw new IllegalArgumentException(
                    "Number of products must be greater than zero!"
            );
        }

        if (numberOfProducts > buttons.size()) {
            throw new RuntimeException(
                    "Requested products exceed available products!"
            );
        }

        for (int i = 0; i < numberOfProducts; i++) {

            int expectedCount = initialCount + i + 1;

            List<WebElement> currentButtons =
                    driver.findElements(addToCartButtons);

            wait.until(
                    ExpectedConditions.elementToBeClickable(currentButtons.get(i))
            ).click();

            final int countToWaitFor = expectedCount;

            wait.until(driver -> getCartCount() >= countToWaitFor);
        }

        System.out.println(
                numberOfProducts + " products added successfully!"
        );

        System.out.println(
                "Final Cart Count: " + getCartCount()
        );
    }
}
