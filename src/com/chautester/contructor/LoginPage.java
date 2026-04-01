package com.chautester.contructor;

public class LoginPage {

    //Chỉ muốn chạy với trình duyệt Chrome, mặc định chạy với Chrome
    public LoginPage(){
        System.out.println("Khởi tạo driver Chrome");
        //Webdriver driver = new ChromeDriver();
    }

    //Có nhiều trình duyệt để chạy
    public LoginPage(String browser){
        System.out.println("Khởi tạo driver điều khiển trình duyệt " + browser);
        if (browser.equalsIgnoreCase("chrome")){
            System.out.println("Khởi tạo driver Chrome");
            //Webdriver driver = new ChromeDriver();
        } else if (browser.equalsIgnoreCase("edge")) {
            System.out.println("Khởi tạo driver Edge");
            //Webdriver driver = new EdgeDriver();
        }else if (browser.equalsIgnoreCase("firefox")) {
            System.out.println("Khởi tạo driver FireFox");
            //Webdriver driver = new FireFox Driver();
        } else {
            System.out.println("Trình duyệt không hỗ trợ. Vui lòng chọn Chrome, FireFox hoặc Edge");
        }

        System.out.println("Navigate to URL: https://anhtester.com/crm");
    }

    public void loginCRM(String email, String password){
        System.out.println("Đăng nhập vào CRM với email: " + email + " password: " + password);
    }

    public void verifyLoginSuccess(){
        System.out.println("Đăng nhập thành công!!");
    }

    public void verifyLoginFailed(){
        System.out.println("Đăng nhập thất bại! Vui lòng kiểm tra lại email và password.");
    }

}
