package com.lakshya;

public class varargs {
    static int factorial(int n){
        if(n==0 || n ==1 ){
            return 1;
        }
        else{
            return n*factorial(n-1);
        }
    }
    static int sum(int ...arr){

        int result = 0;
        for(int a : arr){
           result +=a;
        }
        return result;
    }
    static void main(String[] args) {
        System.out.println(sum(1,2,3,4,44,4,4,4,4,4,4,4,43,3,2,5,654322));

        System.out.println(factorial(5));
    }
}
