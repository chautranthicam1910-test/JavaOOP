package com.chautester.tinhkethua;

public class BasePage {
    private String driver;

    public BasePage(String driver){
        this.driver = driver;
    }

    public String getDriver(){
        return driver;
    }

    public void logout(){
        System.out.println("Đăng xuất khỏi hệ thống");
    }

    public void checkNotifications(){
        System.out.println("Kiem tra thong bao moi");

    }

    public void searchCommon(String text){
        System.out.println("Tim kiem voi tu khoa: " + text);
    }


}
