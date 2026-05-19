package saucedemo.Base;

import com.microsoft.playwright.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {
    protected Playwright playwright;
    protected Browser browser;
    protected Page page;


    @BeforeMethod
    public void setUp(){
        playwright= Playwright.create();
        browser= playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
        );
        BrowserContext context= browser.newContext();
        page= context.newPage();
        page.navigate("https://www.saucedemo.com/");
    }

    @AfterMethod
    public void tearDown(){
        page.close();
        browser.close();
        playwright.close();
    }

}
