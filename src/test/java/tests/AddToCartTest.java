
package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductPage;

public class AddToCartTest extends BaseTest {

    // Common test report headings
    private void printTestHeader(String testName) {

        System.out.println("\n");
        System.out.println("==================================================");
        System.out.println("TEST CASE : " + testName);
        System.out.println("==================================================");
    }

    private void printStep(String message) {

        System.out.println("[STEP] " + message);
    }

    private void printPass(String message) {

        System.out.println("[PASS] " + message);
    }

    private void printFail(String message) {

        System.out.println("[FAIL] " + message);
    }

    private void printTestFooter(String testName, boolean passed) {

        System.out.println("\n--------------------------------------------------");
        System.out.println("TEST CASE RESULT : " + testName);
        System.out.println("STATUS           : " + (passed ? "PASS" : "FAIL"));
        System.out.println("--------------------------------------------------");
    }

    // TC_004: Add Single Product to Cart

    @Test
    public void verifySingleProductAddedToCart() {

        String testName = "TC_004 - SINGLE PRODUCT ADDED TO CART";
        boolean passed = false;

        printTestHeader(testName);

        try {

            LoginPage loginPage = new LoginPage(driver);
            ProductPage productPage = new ProductPage(driver);
            CartPage cartPage = new CartPage(driver);

            // Step 1: Login
            printStep("Login to the application.");

            loginPage.login();

            printPass("User logged in successfully.");

            // Step 2: Verify product listing
            printStep("Verify product listing.");

            Assert.assertTrue(
                    productPage.isProductListingDisplayed(),
                    "Product listing is not displayed!"
            );

            printPass("Product listing is displayed.");

            // Step 3: Verify product details
            printStep("Verify product names and prices.");

            System.out.println(
                    "Product Names: " + productPage.getProductNames()
            );

            System.out.println(
                    "Product Prices: " + productPage.getProductPrices()
            );

            printPass("Product details retrieved successfully.");

            // Step 4: Add first product to cart
            printStep("Add first product to cart.");

            productPage.addFirstProductToCart();

            printPass("First product added successfully.");

            // Step 5: Open cart drawer
            printStep("Open cart drawer.");

            cartPage.openCartDrawer();

            // Step 6: Verify cart quantity
            printStep("Verify cart quantity.");

            Assert.assertEquals(
                    cartPage.getCartCount(),
                    1,
                    "Cart quantity should be 1!"
            );

            printPass("Cart quantity is 1.");

            // Step 7: Verify actual cart item count
            printStep("Verify actual cart item count.");

            Assert.assertEquals(
                    cartPage.getCartItemsCount(),
                    1,
                    "Cart should display exactly 1 product!"
            );

            printPass("Exactly 1 product is displayed in cart.");

            // Step 8: Print cart details
            cartPage.printCartDetails();

            passed = true;

        } catch (Exception e) {

            printFail("Test execution failed: " + e.getMessage());
            throw e;

        } finally {

            printTestFooter(testName, passed);
        }
    }


    // TC_005: Add Multiple Products to Cart
    @Test
    public void verifyMultipleProductsAddedToCart() {

        String testName = "TC_005 - MULTIPLE PRODUCTS ADDED TO CART";
        boolean passed = false;

        printTestHeader(testName);

        try {

            LoginPage loginPage = new LoginPage(driver);
            ProductPage productPage = new ProductPage(driver);
            CartPage cartPage = new CartPage(driver);

            printStep("Login to the application.");
            loginPage.login();
            printPass("User logged in successfully.");

            printStep("Verify product listing.");
            Assert.assertTrue(
                    productPage.isProductListingDisplayed(),
                    "Product listing is not displayed!"
            );
            printPass("Product listing is displayed.");

            printStep("Add two products to cart.");
            productPage.addMultipleProductsToCart(2);
            printPass("Two products added successfully.");

            printStep("Open cart drawer.");
            cartPage.openCartDrawer();

            printStep("Verify cart quantity.");
            Assert.assertEquals(
                    cartPage.getCartCount(),
                    2,
                    "Cart quantity should be 2!"
            );
            printPass("Cart quantity is 2.");

            printStep("Verify actual cart item count.");
            Assert.assertEquals(
                    cartPage.getCartItemsCount(),
                    2,
                    "Cart should display exactly 2 products!"
            );
            printPass("Exactly 2 products are displayed in cart.");

            cartPage.printCartDetails();

            passed = true;

        } catch (Exception e) {

            printFail("Test execution failed: " + e.getMessage());
            throw e;

        } finally {

            printTestFooter(testName, passed);
        }
    }

    // TC_006: Remove Product from Cart
    @Test
    public void verifyRemoveProductFromCart() {

        String testName = "TC_006 - REMOVE PRODUCT FROM CART";
        boolean passed = false;

        printTestHeader(testName);

        try {

            LoginPage loginPage = new LoginPage(driver);
            ProductPage productPage = new ProductPage(driver);
            CartPage cartPage = new CartPage(driver);

            printStep("Login to the application.");
            loginPage.login();
            printPass("User logged in successfully.");

            printStep("Add first product to cart.");
            productPage.addFirstProductToCart();
            printPass("Product added successfully.");

            printStep("Open cart drawer.");
            cartPage.openCartDrawer();

            printStep("Verify cart before removal.");
            Assert.assertEquals(
                    cartPage.getCartCount(),
                    1,
                    "Cart should contain 1 product before removal!"
            );
            printPass("Cart contains 1 product.");

            cartPage.printCartDetails();

            printStep("Remove first product from cart.");
            cartPage.removeFirstCartItem();

            printStep("Verify cart is empty.");
            Assert.assertEquals(
                    cartPage.getCartCount(),
                    0,
                    "Cart should be empty after removal!"
            );
            printPass("Cart quantity is 0.");

            Assert.assertFalse(
                    cartPage.isCheckoutButtonDisplayed(),
                    "Checkout button should not be displayed when cart is empty!"
            );
            printPass("Checkout button is not displayed.");

            Assert.assertTrue(
                    cartPage.isContinueShoppingButtonDisplayed(),
                    "Continue Shopping button should be displayed!"
            );
            printPass("Continue Shopping button is displayed.");

            passed = true;

        } catch (Exception e) {

            printFail("Test execution failed: " + e.getMessage());
            throw e;

        } finally {

            printTestFooter(testName, passed);
        }
    }

    // TC_008: Checkout Without Products
    @Test
    public void verifyCheckoutWithoutProducts() {

        String testName = "TC_008 - CHECKOUT WITHOUT PRODUCTS";
        boolean passed = false;

        printTestHeader(testName);

        try {

            LoginPage loginPage = new LoginPage(driver);
            CartPage cartPage = new CartPage(driver);

            printStep("Login to the application.");
            loginPage.login();
            printPass("User logged in successfully.");

            printStep("Open cart drawer without adding products.");
            cartPage.openCartDrawer();

            printStep("Verify cart quantity is zero.");
            Assert.assertEquals(
                    cartPage.getCartCount(),
                    0,
                    "Cart should be empty!"
            );
            printPass("Cart is empty.");

            printStep("Verify Checkout button is not displayed.");
            Assert.assertFalse(
                    cartPage.isCheckoutButtonDisplayed(),
                    "Checkout button should not be displayed!"
            );
            printPass("Checkout button is not displayed.");

            printStep("Verify Continue Shopping button is displayed.");
            Assert.assertTrue(
                    cartPage.isContinueShoppingButtonDisplayed(),
                    "Continue Shopping button should be displayed!"
            );
            printPass("Continue Shopping button is displayed.");

            passed = true;

        } catch (Exception e) {

            printFail("Test execution failed: " + e.getMessage());
            throw e;

        } finally {

            printTestFooter(testName, passed);
        }
    }
}
