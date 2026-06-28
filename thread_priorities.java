package com.lakshya;

class MyThr extends Thread{
    public MyThr(String name){
        super(name);
    }

    public void run(){
        int i = 34;
        for(int j = 0 ; j<=200 ; j++){
            System.out.println("Thank You " + this.getName());
        }
    }
}

public class thread_priorities {
    static void main(String[] args) {
        MyThr t1 = new MyThr("Lakshya(VIP)");
        t1.setPriority(Thread.MAX_PRIORITY);
        MyThr t2 = new MyThr("Harry");
        MyThr t3 = new MyThr("Harry1");
        MyThr t4 = new MyThr("Harry2");
        t4.setPriority(Thread.MIN_PRIORITY);
        MyThr t5 = new MyThr("Harry3");
        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();

    }
}
