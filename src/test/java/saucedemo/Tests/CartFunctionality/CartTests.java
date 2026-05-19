package saucedemo.Tests.CartFunctionality;

import com.microsoft.playwright.Page;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import saucedemo.Base.BaseTest;
import saucedemo.Pages.CartPage;
import saucedemo.Pages.LoginPage;
import saucedemo.Pages.ProductsPage;

public class CartTests extends BaseTest {
    private ProductsPage productsPage;
    private CartPage cartPage;

    @BeforeMethod
    public void loginAndGoToCart() {
        new LoginPage(page).login("standard_user", "secret_sauce");
        productsPage = new ProductsPage(page);
        cartPage = new CartPage(page);
    }

    @Test(description = "Item added to cart appears in cart view")
    public void testItemAppearsInCart() {
        String product = "Sauce Labs Backpack";
        productsPage.addProductToCart(product);
        productsPage.goToCart();
        Assert.assertTrue(
                cartPage.getCartItemNames().contains(product),
                "Cart should contain the product that was added"
        );
    }

    @Test(description = "Removing an item from the cart works")
    public void testRemoveItemFromCart() {
        String product = "Sauce Labs Backpack";
        productsPage.addProductToCart(product);
        productsPage.goToCart();
        Assert.assertEquals(cartPage.getCartItemCount(), 1,
                "Cart should have 1 item before removal");
        cartPage.removeItem(product);
        Assert.assertEquals(cartPage.getCartItemCount(), 0,
                "Cart should be empty after removing the item");
    }

    @Test(description = "Multiple items all appear in cart")
    public void testMultipleItemsInCart() {
        productsPage.addProductToCart("Sauce Labs Backpack");
        productsPage.addProductToCart("Sauce Labs Bike Light");
        productsPage.addProductToCart("Sauce Labs Bolt T-Shirt");
        productsPage.goToCart();

        Assert.assertEquals(cartPage.getCartItemCount(), 3,
                "Cart should contain 3 items");
    }

    @Test(description = "Continue shopping returns to products page")
    public void testContinueShopping() {
        productsPage.addProductToCart("Sauce Labs Backpack");
        productsPage.goToCart();
        cartPage.continueShopping();
        Assert.assertTrue(page.url().contains("inventory"),
                "Should navigate back to products page");
    }
}

