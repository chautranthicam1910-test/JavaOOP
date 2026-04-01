package com.chautester.tinhdonggoi;

public class BaseTest {
    private String driver;
    private boolean headless;

    public boolean isReport() {
        return report;
    }

    public void setReport(boolean report) {
        this.report = report;
    }

    public boolean isHeadless() {
        return headless;
    }

    public void setHeadless(boolean headless) {
        this.headless = headless;
    }

    private boolean report;

    public BaseTest(String driver, boolean headless, boolean report){
        this.driver = driver;
    }

    public String getDriver(){
        return driver;
    }

    public void setDriver(String driver){
        this.driver = driver;
    }

    //Khai bao them cac ham Private hoac Public tuy nhu cau su dung

    private boolean callAPIJira(String projectName, String id, String status){
        //Goi API den Jira de tao moi mot issue voi projectName va id
        return true;
    }

    public void generateResult(String status){
        //Dua thong tin cua test case
        callAPIJira("CRM", "CT123", "Passed");
    }
}
