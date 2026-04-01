package com.chautester.tinhkethua;

public class Student extends Person {


    private String address;
    private  float weight;

    public Student(String name, int age, String address, float height, float weight) {
        super(name, age, height); //Gọi constructor của lớp cha Person
        this.address = address;
        this.weight = weight;
    }

    //2 hàm này là của lớp Student
    public String getAddress(){

        return address;
    }

    public float getWeight(){

        return weight;
    }

    public void getInfo(){
        super.getInfo(); //Gọi phương thức của lớp cha Person


        System.out.println("Đay là class con Student");
        /*System.out.println("Name: " + this.name);
        System.out.println("Age: " + this.age);
        System.out.println("Height: " + this.height);*/
        System.out.println("Weight: " + this.weight);
        System.out.println("Address: " + this.address);
    }

    public void testGetInfoOfStudent(){
        Person person = new Person("Chau", 29, 1.60f);
        //person.getInfo();
        getInfo();

        super.getInfo(); //Gọi phương thưc của lớp cha Person, thêm từ khóa supper để phân biệt với lớp con Student
    }

    public void testTinhDiemTrungBinh(){
        Person person = new Person("Chau", 29, 1.60f);
        person.getInfo();

        super.getInfo(); //Gọi phương thưc của lớp cha Person
    }

    public static void main(String[] args) {
        Student student = new Student("Chau", 29, "An Giang", 1.60f, 46f);
        student.getInfo();
    }

}
