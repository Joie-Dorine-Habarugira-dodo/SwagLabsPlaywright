package saucedemo.Pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.util.List;

public class CartPage {
    private Page page;

    private static final String cartItems = ".cart_item";
    private static final String itemName = ".inventory_item_name";
    private static final String checkoutButton = "[data-test='checkout']";
    private static final String continueButton = "[data-test='continue-shopping']";

    public CartPage(Page page){
           this.page=page;
    }

    public List<String> getCartItemNames(){
        return page.locator(itemName).allTextContents();
    }

    public int getCartItemCount() {
        return page.locator(cartItems).count();
    }

    public void removeItem(String productName) {
        page.locator(cartItems)
                .filter(new Locator.FilterOptions()
                        .setHasText(productName))
                .locator("button")
                .click();
    }

    public void proceedToCheckout() {
        page.click(checkoutButton);
    }

    public void continueShopping() {
        page.click(continueButton);
    }
}


