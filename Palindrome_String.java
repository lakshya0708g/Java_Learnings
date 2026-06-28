package com.lakshya;

import java.util.Scanner;

public class Palindrome_String {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string to check if Palindrome : ");
        String a = sc.next();

        int start = 0 ;
        int end = a.length() -1 ;
        boolean oo = true;

        while(start < end){
            if(a.charAt(start) != a.charAt(end)){
                oo = false;
                break;
            }
            start ++;
            end --;
        }

        if(oo){
            System.out.println("Yes it is a Palindrome !!!");
        }
        else {
            System.out.println("Not a Palindrome !!!");
        }
    }
}
