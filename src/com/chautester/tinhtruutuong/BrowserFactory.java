package com.chautester.tinhtruutuong;

public interface BrowserFactory {
    void createBrowser();

    void createBrowser(String browserName);

    void closeBrowser();

    void setUpWindowSize(String width, String height);
}
