package com.qa.opencart.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.opencart.base.BaseTest;
import com.qa.opencart.constants.AppConstants;

public class LoginPageTest extends BaseTest

{
  @Test(priority=1)
  public void loginPageTitleTest() {
	   loginPage =homePage.navigateToLoginPage();
	  String actualTitle = loginPage.getLoginPageTitle();
	  
	 System.out.println("actual title is :" + actualTitle);
	 Assert.assertEquals(actualTitle,AppConstants.LOGIN_PAGE_TITLE);
  }
  
  @Test(priority=2)
  public void forgotPwdLinkTest() {
	  boolean flag= loginPage.isForgotPwdLinkExist();
	  Assert.assertTrue(flag);
  }
  
  @Test(priority=3)
  public void loginTest() {
	  boolean flag= loginPage.doLogin(prop.getProperty("username").trim(), prop.getProperty("password").trim());
	  Assert.assertTrue(flag);
  }
}
