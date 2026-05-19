package saucedemo.Pages;

import com.microsoft.playwright.Page;

public class LoginPage {
    private Page page;
    private static String usernameInput= "#user-name";
    private static String passwordInput= "#password";
    private static String loginButton= "#login-button";
    private static String errorMessage= "[data-test='error']";
    private static String menuButton= "#react-burger-menu-btn";
    private static String logoutButton= "#logout_sidebar_link";
    private static String loginContainer= "[data-test='login-container']";

    public LoginPage(Page page){
        System.out.println(page);
        this.page= page;
    }

    public boolean isLoaded(){
        return page.isVisible(loginContainer);
    }

    public void login(String username, String password){
        page.fill(usernameInput, username);
        page.fill(passwordInput, password);
        page.click(loginButton);
    }

    public String getErrorMessage(){
        return page.textContent(errorMessage);
    }

    public boolean isErrorVisible() {
        return page.isVisible(errorMessage);
    }

    public void logout(){
        page.click(menuButton);
        page.click(logoutButton);
    }
}
