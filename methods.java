package com.lakshya;
import java.util.Scanner ;
public class methods {
    static void change(int []arr ){
        arr[0] = 98;
    }
    static void tell(){
        System.out.println("ha ha ha ha ha hah ha ha ha ha ha ha ha ha ha ha ha ha ");
    }
    static int logic(int a, int b){
        int z;
        if(a>b){
            z = a+b ;
        }
        else {
            z = (a + b)*3;
        }
        return z;
    }
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("a = ");
        int a =sc.nextInt();
        System.out.print("b = ");
        int b = sc.nextInt();
        int c = logic (a,b);
        System.out.println(c);
//        tell();/
    int [] marks = {52 ,73 ,77 , 89 , 98, 94};
    change(marks);
        System.out.println("The value value of marks[0] after change is : " + marks[0]);
    }
//    also method over loading
}