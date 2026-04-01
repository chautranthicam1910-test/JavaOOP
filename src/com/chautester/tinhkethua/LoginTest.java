package com.chautester.tinhkethua;

public class LoginTest {

    public static void main(String[] args) {
        LoginPage loginPage = new LoginPage("Chrome");
        loginPage.loginCRM("admin@example.com", "123");
        loginPage.verifyLoginSuccess();
        loginPage.logout();

    }

}
