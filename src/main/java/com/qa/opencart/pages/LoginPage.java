package com.qa.opencart.pages;

import com.microsoft.playwright.Page;

public class LoginPage 
{
    private Page page;
	
	 //1.String locators-- OR
    private String emailId= "//input[@id='input-email']";
    private String password= "//input[@id='input-password']";
    private String loginBtn= "//input[@value='Login']";
    private String forgotPwdLink= "//div[@class='form-group']//a[text()='Forgotten Password']";
    private String logoutLink= "//a[text()='Logout']";
    
    
   //2.Page constructor:
    public LoginPage(Page page)
	{
		this.page=page;
	}
	
	//3.Page actions:
	public String getLoginPageTitle()
	{
		String title = page.title();
		System.out.println("page title:" + title);
		return title;
	}
	
	
	public boolean isForgotPwdLinkExist()
	{
		return page.isVisible(forgotPwdLink);
		
	}
	
	public boolean doLogin(String un, String pwd)
	{
		page.fill(emailId, un);
		page.fill(password, pwd);
		page.click(loginBtn);
		if(page.isVisible(logoutLink))
		{
			System.out.println("login is successful");
		}
		 else
		 {
			 System.out.println("login is failed");
		
		return true;
		 }
		 return false;
}
	
}
