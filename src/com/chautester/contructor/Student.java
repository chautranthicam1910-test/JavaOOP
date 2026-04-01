package com.chautester.contructor;

public class Student {
    //Thuộc tính
    public int id;
    public String name;
    public int age;
    public String gender;

    //Hàm xây dựng có tên trùng với tên class
    //Không có void, Không có kiểu trả về
    //Hàm xây dựng dùng để khởi tạo giá trị ban đầu cho các thuộc tính trong class
    //Hoặc dùng để xử lý trước một công việc gì đó: khởi tạo browser, mở url, connect API để get token

    /*public Student(){
        //Hàm xây dựng mặc định (default contructor)
        this.id = 001;
        this.name = "Phuong";
    }

    public Student(int id, String name, int age, String gender) {
        this.id = id;
        this.name = name + " - Lớp: CNTT";
        this.age = age;
        this.gender = gender;
    }*/
    
    public void displayInfo(){
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
    }

}
