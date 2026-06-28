package com.lakshya;

import java.util.Scanner;

class MyException extends Exception{
    @Override
    public String toString() {
        return super.toString() + "I am too string";
    }

    @Override
    public String getMessage(){
        return super.getMessage() + "I am getMessage()" ;
    }
}


public class exceptionClass {
    static void main(String[] args) {
        int a ;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        a = sc.nextInt();
        if (a<99){
            try{
                throw new MyException();
            }catch (Exception e){
               System.out.println(e.getMessage());
              System.out.println(e.toString());
              System.out.println(e);
              e.printStackTrace();
            }

        }

    }
}
