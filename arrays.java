package com.lakshya;

public class arrays {
    static void main(String[] args) {
        int[]marks = {1,2,3,4,5,6,7,8,9,10};
        String[] name = {"Harry","Porter","Lakshyaa","Yo YO Honey Singh"};
        System.out.println(marks.length);
        for(int i=0 ; i < marks.length ; i++){
            System.out.println(marks[i]);
        }

        for (int element : marks){
            System.out.println(element);
        }



        int[][] flats = new int [2][3];
        flats[0][0] = 100;
        flats[0][1] = 101;
        flats[0][2] = 102;
        flats[1][0] = 200;
        flats[1][1] = 201;
        flats[1][2] = 202;
        for(int i=0 ; i < flats.length ; i++) {
            for (int j = 0; j < flats[i].length; j++) {
                System.out.print(flats[i][j]);
                System.out.print(" ");
            }
            System.out.println();

        }

    }
}
