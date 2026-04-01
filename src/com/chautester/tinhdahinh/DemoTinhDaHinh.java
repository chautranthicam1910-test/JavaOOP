package com.chautester.tinhdahinh;

public class DemoTinhDaHinh {
    public static void main(String[] args) {
        TinhDaHinh_NapChong.clickElement();
        TinhDaHinh_NapChong.clickElement(3);
        TinhDaHinh_NapChong.clickElement("login", 10);

        TinhDaHinh_NapChong.setText("element" , 10);

    }
}
