package saucedemo.Pages;

import com.microsoft.playwright.Page;

public class CheckoutPage {

    private final Page page;

    private static final String first_name = "[data-test='firstName']";
    private static final String last_name = "[data-test='lastName']";
    private static final String postal_code = "[data-test='postalCode']";
    private static final String continue_button = "[data-test='continue']";
    private static final String finish_button = "[data-test='finish']";
    private static final String summary_total = ".summary_total_label";
    private static final String complete_header = ".complete-header";
    private static final String error_Msg = "[data-test='error']";

    public CheckoutPage(Page page) {
        this.page = page;
    }

    public void fillPersonalInfo(String firstName, String lastName, String postalCode) {
        page.fill(first_name, firstName);
        page.fill(last_name, lastName);
        page.fill(postal_code, postalCode);
    }

    public void clickContinue() {
        page.click(continue_button);
    }

    public void clickFinish() {
        page.click(finish_button);
    }

    public String getOrderTotal() {
        return page.textContent(summary_total);
    }

    public boolean isOrderComplete() {
        return page.isVisible(complete_header);
    }

    public String getCompleteHeaderText() {
        return page.textContent(complete_header);
    }

    public boolean isErrorVisible() {
        return page.isVisible(error_Msg);
    }

    public String getErrorMessage() {
        return page.textContent(error_Msg);
    }
}