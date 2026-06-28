package com.lakshya;

import java.util.Random;
import java.util.Scanner;

public class GuessTheNumber {

    static void main(String[] args) {
        int count = 0;
        Scanner sc = new Scanner(System.in);

        Random rn = new Random();
        int r = rn.nextInt(100);
    while(true) {
        System.out.print("Enter your choice : ");
        int n = sc.nextInt();
        count++;
             if (n > r) {
                System.out.println("Number is grater");
            } else if (n < r) {
                 System.out.println("Number is less");
             }
            else if (n == r) {
                System.out.println("You predict the right no. !!!");
                break;
            }
        }
        System.out.println("Score = "+ count);

    }

}
