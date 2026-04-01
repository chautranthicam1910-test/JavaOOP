package com.chautester.package1;

import com.chautester.PhamViTruyCap.Computer;
import com.chautester.PhamViTruyCap.Flower;

public class Information {
    public static void main(String[] args) {
        Flower flower = new Flower();

        //flower.getFlowerInfo(); //Không được do khác package

        Computer computer = new Computer();
        //computer.getComputerInfo(); //Không được do khác package NHƯNG không thông qua kế thừa
    }
}
