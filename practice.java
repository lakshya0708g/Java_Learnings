package com.lakshya;
import java.util.Scanner;
public class practice {
    public static void main(String[] args) {
//        Question
//        System.out.println("What is your name : ");
        Scanner sc = new Scanner(System.in);
//        String name = sc.next() ;
//        System.out.println("Hello " + name + " have a good day!!!");


        System.out.print("Enter Physics marks : ");
        int p = sc.nextInt();
        System.out.print("Enter Chemistry marks : ");
        int c = sc.nextInt();
        System.out.print("Enter Maths marks : ");
        int m = sc.nextInt();
        System.out.print("Enter English marks : ");
        int e = sc.nextInt();
        System.out.print("Enter CS marks : ");
        int cs = sc.nextInt();
        float pt = (p+c+m+e+cs)/5f ;
        System.out.print("Your persantage of marks is : ");
        System.out.println(pt);

    }
}
