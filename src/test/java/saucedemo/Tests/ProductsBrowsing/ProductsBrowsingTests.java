package saucedemo.Tests.ProductsBrowsing;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import saucedemo.Base.BaseTest;
import saucedemo.Pages.LoginPage;
import saucedemo.Pages.ProductsPage;

import java.util.Collections;
import java.util.List;

public class ProductsBrowsingTests extends BaseTest {
    private ProductsPage productsPage;
    private String productName= "Sauce Labs Backpack";

    @BeforeMethod
    public void loginAndGoToProducts(){
        new LoginPage(page).login("standard_user","secret_sauce");
        productsPage = new ProductsPage(page);
    }

    @Test
    public void addToCartTest(){
        productsPage.addProductToCart(productName);
        Assert.assertEquals(productsPage.getCartCount(),"1");
    }

    @Test
    public void removeFromCartTest(){
        productsPage.addProductToCart(productName);
        productsPage.removeFromCart();
        Assert.assertEquals(productsPage.isRemoveButtonVisible(), false);
    }

    @Test
    public void sortAToZTest(){
    productsPage.sortBy("az");
    List<String> productNames = productsPage.getProductNames();
    List<String> sortedNames= productNames.stream().sorted().toList();
    Assert.assertEquals(sortedNames,productNames);
    }

    @Test
    public void sortBToZTest(){
        productsPage.sortBy("za");
        List<String> productNames=  productsPage.getProductNames();
        List<String> reversedNames= productNames.stream().sorted(Collections.reverseOrder()).toList();
        Assert.assertEquals(reversedNames,productNames);
    }

    @Test
    public void sortLowToHighTest(){
        productsPage.sortBy("lohi");
        List<String> productPrices= productsPage.getProductPrices();
        List<String> ascendingPrices= productPrices.stream().sorted().toList();
        Assert.assertEquals(ascendingPrices,productPrices);
    }

    @Test
    public void sortHighToLowTest(){
    productsPage.sortBy("lohi");
    List<String> productPrices= productsPage.getProductPrices();
    List<String> descendingPrices= productPrices.stream().sorted(Collections.reverseOrder()).toList();
    Assert.assertEquals(descendingPrices,productPrices);
    }
}
