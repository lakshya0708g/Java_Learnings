package com.lakshya;
import java.util.Scanner;
public class hii {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter string :");
//        String st = sc.nextLine();
//        System.out.printf("The entered String is %s ", st);
//     String name = new String("s");
//        System.out.println(name);
//        int a = 4 ;
//        float b = 3.4f ;
//        System.out.printf("The Value of a is %d and the valve of b is %f \n" , a,b);
        String name = " Lakshya" ;
        int value = name.length();
        String lstring = name.toLowerCase();
        String upstring = name.toUpperCase();
        String trimmedstr = name.trim();
        System.out.println(trimmedstr);
        System.out.println(upstring);
        System.out.println(lstring);
        System.out.println(value);

    }
}
