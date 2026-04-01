package com.chautester.objectclass;

public class DemoAnonynmous {
    public static void main(String[] args) {
        new LoginPage().loginCRM("customer@example.com", "123");
        new LoginPage().verifyLoginFailed();
        new LoginPage().verifyLoginSuccess();
        new Student(111, "Nghia", 29, "Nam").displayInfo();

    }
}
