
package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductPage;

public class ProductSortingTest extends BaseTest {

    @Test
    public void verifyLowestToHighestPriceSorting() {

        System.out.println("\n==========================================");
        System.out.println("TEST CASE : PRODUCT SORTING - LOW TO HIGH");
        System.out.println("==========================================");

        LoginPage loginPage = new LoginPage(driver);
        ProductPage productPage = new ProductPage(driver);

        // Step 1: Login
        loginPage.login();
        System.out.println("[PASS] Login successful.");

        // Step 2: Verify product listing
        Assert.assertTrue(
                productPage.isProductListingDisplayed(),
                "Product listing is not displayed!"
        );

        System.out.println("[PASS] Product listing displayed.");

        // Step 3: Sort products from lowest to highest
        productPage.sortByLowestPrice();
        // Step 4: Print prices after sorting
        System.out.println(
                "Prices after Lowest to Highest sorting: "
                        + productPage.getProductPrices()
        );

// Step 5: Verify ascending price order
        Assert.assertTrue(
                productPage.arePricesSortedAscending(),
                "Products are not sorted from lowest to highest price!"
        );

        System.out.println("[PASS] Products sorted from lowest to highest.");

        // Step 5: Verify ascending price order
        Assert.assertTrue(
                productPage.arePricesSortedAscending(),
                "Products are not sorted from lowest to highest price!"
        );

        System.out.println("[PASS] Products sorted from lowest to highest.");
        System.out.println("Sorted Prices: " + productPage.getProductPrices());
    }

    @Test
    public void verifyHighestToLowestPriceSorting() {

        System.out.println("\n==========================================");
        System.out.println("TEST CASE : PRODUCT SORTING - HIGH TO LOW");
        System.out.println("==========================================");

        LoginPage loginPage = new LoginPage(driver);
        ProductPage productPage = new ProductPage(driver);

        // Step 1: Login
        loginPage.login();
        System.out.println("[PASS] Login successful.");

        // Step 2: Verify product listing
        Assert.assertTrue(
                productPage.isProductListingDisplayed(),
                "Product listing is not displayed!"
        );

        System.out.println("[PASS] Product listing displayed.");

        // Step 3: Sort products from highest to lowest
        productPage.sortByHighestPrice();
// Step 4: Print prices after sorting
        System.out.println(
                "Prices after Highest to Lowest sorting: "
                        + productPage.getProductPrices()
        );

// Step 5: Verify descending price order
        Assert.assertTrue(
                productPage.arePricesSortedDescending(),
                "Products are not sorted from highest to lowest price!"
        );

        System.out.println("[PASS] Products sorted from highest to lowest.");
        // Step 4: Verify descending price order
        Assert.assertTrue(
                productPage.arePricesSortedDescending(),
                "Products are not sorted from highest to lowest price!"
        );

        System.out.println("[PASS] Products sorted from highest to lowest.");
        System.out.println("Sorted Prices: " + productPage.getProductPrices());
    }
}
