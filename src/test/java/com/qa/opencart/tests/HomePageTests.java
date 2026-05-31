package com.qa.opencart.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;


import com.qa.opencart.base.BaseTest;
import com.qa.opencart.constants.AppConstants;


public class HomePageTests extends BaseTest
{

    @Test
    public void homePageTitleTest() {
        String actualTitle = homePage.getHomePageTitle();
        Assert.assertEquals(actualTitle,AppConstants.HOME_PAGE_TITLE);
    }

    @Test
    public void homePageUrlTest() {
        String pageUrl = homePage.getHomePageURL();
        Assert.assertEquals(pageUrl,prop.getProperty("url").trim(), "Home page URL mismatch!");
    }

    @DataProvider
    public Object[][] getProductData() 
    {
		return new Object[][]
				{
				{ "macBook" }, 
				{ "iPhone" }, 
				
		};

    }
     
    @Test(dataProvider = "getProductData")
    public void searchTest(String productName) 
	{
		String header= homePage.doSearch(productName);
		Assert.assertEquals(header, "Search - " + productName);
		Assert.assertTrue(header.contains(productName), "Search header does not contain product name: " + productName);
  
    }
 }

