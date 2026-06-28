package com.lakshya;

class Base{
    int x;

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    void PrintMe(){
        System.out.println("Bllaahhh ! blahh haa ha");
    }
}
class Derived extends Base{
    int y;

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }
}

public class inheritance {
    static void main(String[] args) {
        Base b =new Base();
        b.setX(12);
        System.out.println(b.getX());
    }
}
