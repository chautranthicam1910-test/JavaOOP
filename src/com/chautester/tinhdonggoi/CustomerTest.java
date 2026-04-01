package com.chautester.tinhdonggoi;

public class CustomerTest {
    public static void main(String[] args) {

        BaseTest baseTest = new BaseTest("Edge", true, true);

        System.out.println("Driver dang su dung: " + baseTest.getDriver());


//        new BaseTest().setDriver("Chrome");
//
//        System.out.println(new BaseTest().getDriver());
    }
}
