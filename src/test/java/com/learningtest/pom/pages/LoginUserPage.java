package com.learningtest.pom.pages;

import com.example.keywords.WebKeyword;
import com.example.managers.PageManager;
import com.microsoft.playwright.options.AriaRole;
import org.testng.Assert;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginUserPage extends  BasePage{
    private String URL_USER = "https://www.saucedemo.com/";
    //private String headerLoginPageUser = "//div[@class='card']//h1";
    //private String buttonClosePopup = "//i[@class='la la-close fs-20']";

    private String inputUserName = "//input[@id='user-name']";
    private String inputPassword = "//input[@id='password']";

    private String buttonLogin = "//input[@id='login-button']";
    private String loginButtonTestId = "login-button";
    private String loginButtonText = "Login";
    private String loginButtonRole = "Login";


    //private String headerDashboardPageUser = "//h1[normalize-space()='Dashboard']";
    //private String alertMessage = "//div[@role='alert']";

    public LoginUserPage loginUserCMS(String userName, String password) {
        WebKeyword.navigate(URL_USER);
        PageManager.getPage().waitForLoadState();
        //WebKeyword.click(buttonClosePopup);
        //WebKeyword.click(buttonAcceptCookie);
        //assertThat(PageManager.getPage().locator(headerLoginPageUser)).hasText("Login to your account.");
        WebKeyword.fill(inputUserName, userName);
        WebKeyword.fill(inputPassword, password);

        //WebKeyword.click(buttonLogin);
        //WebKeyword.clickByTestId(loginButtonTestId);
        //WebKeyword.clickByText(loginButtonText);
        WebKeyword.clickByRole(AriaRole.BUTTON ,loginButtonRole);

        PageManager.getPage().waitForLoadState();
        return this;
    }

//    public LoginUserPage verifyLoginSuccess(){
//        PageManager.getPage().waitForLoadState();
//        Assert.assertTrue(PageManager.getPage().isVisible(headerDashboardPageUser), "FAIL. The button Clear Cache not visible.");
//        return this;
//    }
//
//    public LoginUserPage verifyLoginFail(String message){
//        PageManager.getPage().waitForLoadState();
//        Assert.assertEquals(WebKeyword.textContent(alertMessage), message, "FAIL. The error message not match.");
//        Assert.assertFalse(PageManager.getPage().isVisible(headerDashboardPageUser), "FAIL. The button Clear Cache visible.");
//        return this;
//    }
}
