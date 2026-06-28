package com.lakshya;

public class fiinally {
    public static int greet(){
    try{
        int a = 50;
        int b = 2;
        int c = a/b;
        return c;

    }catch (Exception e){
        System.out.println(e);
    }
        finally {
        System.out.println("This is the end of this program !!!");
    }
    return 0 ;
    }
    static void main(String[] args) {
    int i = greet();
        System.out.println(i);
    }
}
