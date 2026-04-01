package com.chautester.tinhdahinh;

public class TinhDaHinh_NapChong {

    public static void clickElement(){
        System.out.println("Click on element");
    }

    public static void clickElement(double second){
        System.out.println("Click on element with timeout: " + second);
    }

    public static void clickElement(String elementName){
        System.out.println("Click on Element: " + elementName);
    }

    public static void clickElement(String elementName, double second){
        System.out.println("Click on Element: " + elementName + " with timeout: " +second);
    }

    public static void setText(String text){
        System.out.println("Set text on element: " + text);
    }

    public static void setText(String text, double second){
        System.out.println("Set text on element: " + text + " with timeout " + second);
    }
}
