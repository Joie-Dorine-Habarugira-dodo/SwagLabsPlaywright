    package saucedemo.Tests.Authentication;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import saucedemo.Base.BaseTest;
import saucedemo.Pages.LoginPage;
import saucedemo.Pages.ProductsPage;

public class LogTests extends BaseTest {
    private static String username= "standard_user";
    private static String password= "secret_sauce";
    private static String lockedOutUser= "locked_out_user";
    private static String invalidUser = "wrong_user";
    private static String invalidPassword = "wrong_pass";

    LoginPage loginPage;
    ProductsPage productsPage;

    @BeforeMethod
    public void loginPageSetup(){
        loginPage = new LoginPage(page);
        productsPage = new ProductsPage(page);
    }

    @Test
    public void successfulLoginTest(){
        loginPage.login(username, password);
        Assert.assertEquals(productsPage.pageLoaded(), "Products");
    }

    @Test
    public void logoutTest(){
        loginPage.login(username, password);
        loginPage.logout();
        Assert.assertTrue(loginPage.isLoaded());
    }

    @Test(description = "Locked out user sees error message")
    public void testLockedOutUserLogin() {
        LoginPage loginPage = new LoginPage(page);

        loginPage.login(lockedOutUser, password);

        Assert.assertTrue(loginPage.isErrorVisible(),
                "Error message should be visible for locked user");

        Assert.assertTrue(loginPage.getErrorMessage()
                        .contains("locked out"),
                "Error should mention 'locked out'");
    }

    @Test(description = "Wrong credentials show error")
    public void testInvalidCredentials() {
        LoginPage loginPage = new LoginPage(page);
        loginPage.login(invalidUser, invalidPassword);
        Assert.assertTrue(loginPage.isErrorVisible(),
                "Error should appear for invalid credentials");
    }

    @Test(description = "Empty username shows validation error")
    public void testEmptyUsernameValidation() {
        LoginPage loginPage = new LoginPage(page);
        loginPage.login("", password);
        Assert.assertTrue(loginPage.getErrorMessage()
                        .contains("Username is required"),
                "Should show username required error");
    }

    @Test(description = "Empty password shows validation error")
    public void testEmptyPasswordValidation() {
        LoginPage loginPage = new LoginPage(page);
        loginPage.login(username, "");
        Assert.assertTrue(loginPage.getErrorMessage()
                        .contains("Password is required"),
                "Should show password required error");
    }

}
