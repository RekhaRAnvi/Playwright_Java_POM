package com.qa.opencart.base;

import java.util.Properties;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.microsoft.playwright.Page;
import com.qa.opencart.factory.PlaywrightFactory;
import com.qa.opencart.pages.HomePage;
import com.qa.opencart.pages.LoginPage;

public class BaseTest {

    private PlaywrightFactory pf;
    private Page page;
    protected Properties prop;

    protected HomePage homePage;
    protected LoginPage loginPage;

    @BeforeClass
    public void setup() {
        pf = new PlaywrightFactory();
        prop = pf.init_prop();              // store properties correctly
        page = pf.initBrowser(prop);        // pass properties into initBrowser
        homePage = new HomePage(page);      // initialize page object
    }

    @AfterClass
    public void tearDown() {
        if (pf != null) {
            pf.closeBrowser();              // cleanly close browser, context, and playwright
        }
    }
}
