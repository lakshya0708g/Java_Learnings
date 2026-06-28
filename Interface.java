package com.lakshya;

interface Bicycle{
    int a =20;
    void speedup(int increment);
    void appybreak(int decrement);
}

interface blowhorn{
    void namaste();
    void hello();
}

class Avon implements Bicycle , blowhorn{

    void nam(){
        System.out.println("hello");
    }

    @Override
    public void speedup(int increment) {
        System.out.println("speeding up!!");
    }

    @Override
    public void appybreak(int decrement) {
        System.out.println("speeding down!!");
    }

    @Override
    public void namaste() {
        System.out.println("nnaammaassttee!!!!");
    }

    @Override
    public void hello() {
        System.out.println("HHeLLoooo!!!!");
    }
}

public class Interface {
    static void main(String[] args) {
        Avon av= new Avon();
        av.speedup(2);
        System.out.println(av.a);
//        av.a = 45;


    }
}
