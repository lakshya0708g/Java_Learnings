package com.lakshya;

import java.util.Scanner;

public class errorHandling {
    static void main(String[] args) {


//
//        int a = 6;
//        int b = 0;
//        try {
//        int c =a/b;
//        System.out.println("The Result is : " + c);
//        }
//        catch ( Exception e){
//            System.out.println("We Failed to divide and the reason is ");
//            System.out.println(e);
//        }
//        System.out.println("End of Program !!!");



//        int[] marks = new int[5];
//        marks[0] = 7;
//        marks[1] = 56 ;
//        marks[2] = 6 ;
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter the array index");
//        int ind = sc.nextInt();
//
//        System.out.println("Enter the number you want to divide the value with : ");
//        int number = sc.nextInt();
//        try{
//            System.out.println("The value at array index entered is: "+ marks[ind]);
//            System.out.println("The value of array-value/number is : " + marks[ind]/number);
//
//        } catch (ArithmeticException e) {
//            System.out.println("ArithmeticException occured !");
//            System.out.println(e);
//        } catch (ArrayIndexOutOfBoundsException e) {
//            System.out.println("ArrayIndexOutOfBoundsException accured !");
//            System.out.println(e);
//        } catch (Exception e) {
//            System.out.println("Some error occured !!");
//            System.out.println(e);
//        }



        int[] marks = new int[3];
        marks[0] = 7;
        marks[1] = 56 ;
        marks[2] = 6 ;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the index of Array : ");
        int ind = sc.nextInt();
        try {
            System.out.println("Welcome to Error handling");
            try{
                System.out.println(marks[ind]);
            }
            catch(ArrayIndexOutOfBoundsException e){
                System.out.println("Index does't exist");
                System.out.println("Exception in level 2");
            }
        }catch (Exception e){
            System.out.println("Exception in level 1");
        }


    }
}
