package com.lakshya;
import java.util.Scanner;

public class Conditionals {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("What is your age ?");
        int age = sc.nextInt();

        switch (age) {
            case 18 -> System.out.println("Adult");
            case 22 -> System.out.println("job");
            default -> System.out.println("life is ENJOY") ;


//                switch(age){
//                    case 18:
//                        System.out.println("Adult");
//                        break;
//                    case 22:
//                        System.out.println("job");
//                        break;
//                    default:
//                        System.out.println("life is ENJOY");


//        System.out.print("enter your age :");
//        int age = sc.nextInt();
//        System.out.print(" year old");
//        if(age>18){
//            System.out.println("you can drive");
//        }
//        else{
//            System.out.println("no you cant drive");


        }
    }
}
