package com.chautester.tinhkethua;

public class LoginPage extends BasePage{

    public LoginPage(String browser){
        super(browser);

    }

    public void loginCRM(String email, String password){
        System.out.println("Đăng nhập vào CRM với email: " + email + " password: " + password);

        logout(); //Goi ham tu lop cha BasePage
    }

    public void verifyLoginSuccess(){
        System.out.println("Dang nhap thanh cong");

    }

    public void verifyLoginFail(){
        System.out.println("Dang nhap khong thanh cong");
    }


}
