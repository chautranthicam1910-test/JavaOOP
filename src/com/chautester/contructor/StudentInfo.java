package com.chautester.contructor;

public class StudentInfo {
    public static void main(String[] args) {
        //Đối tượng Object
        //Student student1 = new Student(111, "Hồng", 25, "Nữ"); // Hàm xây dựng có tham số
        Student student1 = new Student();
        student1.displayInfo();

        /*Student student2 = new Student(222, "Nga", 28, "ữ");
        student2.displayInfo();

        Student student3 = new Student(333, "Nam", 27, "NAM");
        student3.displayInfo();*/

        /*System.out.println("===============");

        Student student = new Student();
        student.displayInfo();*/
    }
}
