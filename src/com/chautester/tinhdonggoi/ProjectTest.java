package com.chautester.tinhdonggoi;

public class ProjectTest {

    public static void main(String[] args) {
        BaseTest baseTest = new BaseTest("Chrome", false, true);
        System.out.println("Driver dang su dung la: " + baseTest.getDriver());
        System.out.println("Che do headless: " + baseTest.isHeadless());
        System.out.println("Bao cao ket qua: " + baseTest.isReport());
    }
}
