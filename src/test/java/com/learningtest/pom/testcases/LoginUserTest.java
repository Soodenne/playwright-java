package com.learningtest.pom.testcases;

import com.learningtest.common.BaseTest;
import com.learningtest.pom.pages.LoginUserPage;
import org.testng.annotations.Test;

public class LoginUserTest extends BaseTest {
    LoginUserPage loginUserPage;

    @Test
    public void testLoginSuccess() {
        loginUserPage = new LoginUserPage();
        loginUserPage.loginUserCMS("standard_user", "secret_sauce");
                //.verifyLoginSuccess();
    }

    @Test
    public void testLoginFailWithEmailInvalid() {
        loginUserPage = new LoginUserPage();
        loginUserPage.loginUserCMS("standard_user", "secret_sauce123");
                //.verifyLoginFail("Invalid login credentials 123");
    }
}
