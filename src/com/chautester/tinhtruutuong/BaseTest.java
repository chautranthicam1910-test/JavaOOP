package com.chautester.tinhtruutuong;

public class BaseTest implements BrowserFactory, CommonActions{

    private String driver;
    private boolean headless;
    public boolean incognito;

    public BaseTest(String driver, boolean headless, boolean incognito) {
        this.driver = driver;
        this.headless = headless;
        this.incognito = incognito;
    }

    public String getDriver(){
        return driver;
    }

    @Override
    public void createBrowser() {
        System.out.println("Tạo browser mặc định: " + driver);

    }

    @Override
    public void createBrowser(String browserName) {
        System.out.println("");

    }

    @Override
    public void closeBrowser() {

    }

    @Override
    public void setUpWindowSize(String width, String height) {

    }

    @Override
    public void clickElement() {

    }

    @Override
    public void clickElement(String name) {

    }

    @Override
    public void setText(String text, String elementName) {

    }

    @Override
    public String getText(String element) {
        return "";
    }

    @Override
    public void selectDropDown(String option) {

    }
}
