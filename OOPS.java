package com.lakshya;

class Employee{
    int id;
    int age;
    String name;
}



public class OOPS {
    public static void main(String[] args) {
        System.out.println("This is a custom class :");
        Employee harry = new Employee();
        harry.id = 45;
        harry.name ="code with harry";
        System.out.println(harry.name);

    }
}
