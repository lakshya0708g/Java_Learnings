package com.lakshya;

class MyThreadRunnable1 implements Runnable{
    @Override
    public void run() {
        for (int i = 0; i <= 100 ; i ++) {
            System.out.println("I am a Thread 1 not a threat");
        }
    }
}

class MyThreadRunnable2 implements Runnable{
    @Override
    public void run() {
        for (int i = 0; i <= 100 ; i ++) {
            System.out.println("I am a Thread 2 not a threat");
        }
    }
}


public class runrun {
    static void main(String[] args) {
        MyThreadRunnable1 t1 = new MyThreadRunnable1();
        Thread gun1 = new Thread(t1);

        MyThreadRunnable2 t2 = new MyThreadRunnable2();
        Thread gun2 = new Thread(t2);

        gun1.start();
        gun2.start();


    }
}
