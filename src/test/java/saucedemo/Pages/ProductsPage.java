package saucedemo.Pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import saucedemo.Base.BaseTest;

import java.util.List;

public class ProductsPage extends BaseTest {
    private Page page;
    private static String pageTitle= "[data-test='title']";
    private static String product= "[data-test='inventory-item']";
    private static String productName= "[data-test='inventory-item-name']";
    private static String productNames= ".invetory_item_name";
    private static String productPrices= ".invetory_item_price";

    private static String addToCartButton= "#add-to-cart-sauce-labs-backpack";
    private static String RemoveFromCartButton= "#remove-sauce-labs-backpack";
    private static String cartCount = "[data-test= 'shopping-cart-badge']";
    private static String cartButton= "[data-test= 'shopping-cart-link']";

    private static String sortDropdown= "[data-test='product-sort-container']";


    public ProductsPage(Page page) {
        this.page = page;
    }

    public Locator addToCartButton(String productName){
        String formattedName= productName.toLowerCase().replace(" ", "-");
        return page.locator("#add-to-cart-" + formattedName);
    }

    public String pageLoaded(){
        return page.locator(pageTitle).textContent();
    }

    public List<String> getProductNames(){
        return page.locator(productNames).allTextContents();
    }

    public List<String> getProductPrices(){
        return page.locator(productPrices).allTextContents();
    }

    public String getCartCount(){
        return page.textContent(cartCount);
    }
    public void addProductToCart(String productName){
        addToCartButton(productName).click();
    }

    public void removeFromCart(){
        page.locator(RemoveFromCartButton).click();
    }

    public boolean isRemoveButtonVisible(){
        return page.locator(RemoveFromCartButton).isVisible();
    }

    public void sortBy(String sortValue){
        page.selectOption(sortDropdown, sortValue);
    }

    public void goToCart(){
        page.locator(cartButton).click();
    }
}
