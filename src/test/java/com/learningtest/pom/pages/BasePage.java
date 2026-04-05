package com.learningtest.pom.pages;
import com.learningtest.pom.pages.LoginUserPage;

public class BasePage {
    private LoginUserPage loginUserPage;

    public LoginUserPage getLoginUserPage() {
        if (loginUserPage == null) {
            loginUserPage = new LoginUserPage();
        }
        return loginUserPage;
    }
}
