package com.lakshya;

abstract class Base2{
    public Base2(){
        System.out.println("Mein ek constructor hun");
    }
    public void sayHello(){
        System.out.println("Hello !!!");
    }
    abstract public void greet();
}
class Child2 extends Base2{
    @Override
    public void greet() {
        System.out.println("Good Morning !!!");
    }
}

abstract class Clild3 extends Child2{
    public void th(){
        System.out.println("I an good");
    }
}
public class Abstractionn {
    static void main(String[] args) {
        Child2 c1 = new Child2();
        c1.greet();
    }
}
