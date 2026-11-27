
package tests;

import base.BaseTest;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import pages.LoginPage;
import pages.ProductPage;
import pages.CartPage;
import pages.CheckoutPage;

import java.time.Duration;

public class CheckoutTest extends BaseTest {

    // TC_007: Successful order placement
    @Test
    public void verifySuccessfulOrderPlacement() {

        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(20)
        );

        // Step 1: Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login();

        System.out.println("Login successful!");

        // Step 2: Add product to cart
        ProductPage productPage = new ProductPage(driver);
        productPage.addFirstProductToCart();

        Assert.assertEquals(
                productPage.getCartCount(),
                1,
                "Product was not added to cart!"
        );

        // Step 3: Open cart
        CartPage cartPage = new CartPage(driver);
        cartPage.openCartDrawer();

        // Step 4: Verify cart and checkout button
        Assert.assertTrue(
                cartPage.isCartNotEmpty(),
                "Cart should not be empty!"
        );

        Assert.assertTrue(
                cartPage.isCheckoutButtonDisplayed(),
                "Checkout button is not displayed!"
        );

        // Step 5: Click Checkout
        cartPage.clickCheckout();

        // Step 6: Wait for checkout page
        wait.until(
                ExpectedConditions.urlContains("/checkout")
        );

        Assert.assertTrue(
                driver.getCurrentUrl().contains("/checkout"),
                "User was not redirected to checkout page!"
        );

        System.out.println(
                "Checkout Page URL: " + driver.getCurrentUrl()
        );

        // Step 7: Initialize CheckoutPage
        CheckoutPage checkoutPage = new CheckoutPage(driver);

        Assert.assertTrue(
                checkoutPage.isCheckoutFormDisplayed(),
                "Checkout shipping form is not displayed!"
        );

        System.out.println(
                "Checkout form displayed successfully!"
        );

        // Step 8: Fill shipping details
        checkoutPage.fillShippingAddress(
                "Anjali",
                "Sharma",
                "123 Main Street",
                "California",
                "94016"
        );

        // Step 9: Submit shipping form
        checkoutPage.clickSubmit();

        // Step 10: Wait for confirmation page
        wait.until(
                ExpectedConditions.urlContains("/confirmation")
        );

        // Step 11: Verify order placement
        Assert.assertTrue(
                checkoutPage.isOrderSuccessfullyPlaced(),
                "Order confirmation was not displayed!"
        );

        // Step 12: Print order confirmation
        System.out.println(
                "\n========== ORDER CONFIRMATION =========="
        );

        System.out.println(
                "Current URL: " + driver.getCurrentUrl()
        );

        System.out.println(
                checkoutPage.getOrderConfirmationDetails()
        );

        System.out.println(
                "========== END ORDER CONFIRMATION =========="
        );

        System.out.println(
                "TC_007: ORDER PLACEMENT PASSED"
        );
    }
}
