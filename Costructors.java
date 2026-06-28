package com.lakshya;

public class Costructors {
    class Emp{
        private String name ;
        private int id ;

        public Emp(String myName,int myId){
            id = myId;
            name = myName;
        }
        public Emp(){
            id = 00;
            name = "type your name here";
        }

        public String  getname(){return name;}
        public void setname(String n){this.name = n;}
        public void setId (int i){this.id = i;}
        public int getId() { return id;}

    }
     void main(String[] args) {
        Emp lakshya = new Emp();
//        lakshya.setname("Lakshya Yadav");
//        lakshya.setId(21);
         System.out.println(lakshya.getname() +" "+ lakshya.getId());
    }
}
