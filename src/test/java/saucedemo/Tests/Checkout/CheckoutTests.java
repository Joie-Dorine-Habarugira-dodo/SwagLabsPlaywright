package saucedemo.Tests.Checkout;

import saucedemo.Base.BaseTest;

import saucedemo.Pages.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CheckoutTests extends BaseTest {

    private CartPage cartPage;
    private CheckoutPage checkoutPage;

    @BeforeMethod
    public void setupCheckout() {
        new LoginPage(page).login("standard_user", "secret_sauce");
        ProductsPage productsPage = new ProductsPage(page);

        productsPage.addProductToCart("Sauce Labs Backpack");
        productsPage.goToCart();

        cartPage = new CartPage(page);
        checkoutPage = new CheckoutPage(page);
    }

    @Test(description = "Full checkout flow completes successfully")
    public void testCompleteCheckout() {
        cartPage.proceedToCheckout();

        checkoutPage.fillPersonalInfo("John", "Doe", "10001");
        checkoutPage.clickContinue();
        Assert.assertTrue(checkoutPage.getOrderTotal().contains("Total:"));
        checkoutPage.clickFinish();
        Assert.assertTrue(checkoutPage.isOrderComplete());
        Assert.assertTrue(checkoutPage.getCompleteHeaderText().contains("Thank you"));
    }

    @Test(description = "Checkout fails when first name is missing")
    public void testCheckoutWithMissingFirstName() {
        cartPage.proceedToCheckout();
        checkoutPage.fillPersonalInfo("", "Doe", "10001");
        checkoutPage.clickContinue();
        Assert.assertTrue(checkoutPage.isErrorVisible(),
                "Error should appear when first name is missing");
        Assert.assertTrue(
                checkoutPage.getErrorMessage().contains("First Name is required"),
                "Error message should mention first name"
        );
    }

    @Test(description = "Checkout fails when last name is missing")
    public void testCheckoutWithMissingLastName() {
        cartPage.proceedToCheckout();
        checkoutPage.fillPersonalInfo("John", "", "10001");
        checkoutPage.clickContinue();
        Assert.assertTrue(checkoutPage.isErrorVisible(),
                "Error should appear when last name is missing");
    }

    @Test(description = "Checkout fails when postal code is missing")
    public void testCheckoutWithMissingPostalCode() {
        cartPage.proceedToCheckout();
        checkoutPage.fillPersonalInfo("John", "Doe", "");
        checkoutPage.clickContinue();
        Assert.assertTrue(checkoutPage.isErrorVisible(),
                "Error should appear when postal code is missing");
    }
}