package com.lakshya;

import java.util.Arrays;
import java.util.Scanner;

public class LargestNumInArray {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array : ");
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i = 0; i<size ; i++){
            System.out.print("Enter the " + i + " element : ");
            arr[i] = sc.nextInt();
        }
        System.out.println("The Array is " + Arrays.toString(arr));

        int l = arr[0];
        for(int i = 0; i<size ; i++){
            if(arr[i]>l){
                l = arr[i];
            }
        }

        System.out.println("The largest number of the array is given by : " + l);

    }
}
