package com.chautester.objectclass;

public class StudentInfo {
    public static void main(String[] args) {
        Student student1 = new Student(111, "Hoa", 25, "Nữ");
        student1.displayInfo();

        Student student2 = new Student(222, "Trung", 30, "Nam");
        student2.displayInfo();

        Student student3 = new Student(333, "Nga", 28, "Nữ");
        student3.displayInfo();
    }
}
