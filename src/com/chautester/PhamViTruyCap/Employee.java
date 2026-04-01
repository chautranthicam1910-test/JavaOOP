package com.chautester.PhamViTruyCap;

public class Employee {

    //Phạm vi truy cập private: chỉ có thể truy cập trong class này

    private String name = "Lan";
    private int age = 30;

    /*public Employee(){
        this.name = "Lan";
        this.age = 20;
    }*/

    public Employee(String name, int age){
        this.name = name;
        this.age = age;
    }

    public void getInfo(){
        System.out.println("Name: " + name.toUpperCase());
        System.out.println("Age: " + age);
    }
}
