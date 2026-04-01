package com.chautester.tinhtruutuong;

public abstract class DemoAbstractClass {

    //Giống Interface
    abstract public void enterEmail(String email);
    abstract public void enterPassword(String password);

    //Khác Interface
    public void clickLoginButton(){
        System.out.println("Click vào nút Login");
    }

}
