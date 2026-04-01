package com.chautester.tinhtruutuong;

public interface CommonActions {

    void clickElement();

    void clickElement(String name);

    void setText(String text, String elementName);

    String getText(String element);

    void selectDropDown(String option);
}
