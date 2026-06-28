package com.lakshya;


import java.util.Random;
import java.util.Scanner;

public class RockPaperScissor {
    static void main(String[] args) {

            System.out.print("Enter your choice \n0 for rock\n1 for paper\n2 for siccsor   : ");
            Scanner sc = new Scanner(System.in);
            int c = sc.nextInt();

            Random random = new Random();
            int cin = random.nextInt(3);
            System.out.println("Computer chose : " + cin);

            if (c == cin) {
                System.out.println("Draw");
            } else if (c == 0 && cin == 2 || c == 1 && cin == 0 || c == 2 && cin == 1) {
                System.out.println("You win !!!");
            } else {
                System.out.println("Computer Win !!!");
            }



    }
}
