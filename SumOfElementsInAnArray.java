package com.lakshya;

import java.util.Arrays;
import java.util.Scanner;

public class SumOfElementsInAnArray {
    static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the size of Array : ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i=0 ; i<n ; i++ ){
            System.out.print("Enter the " + i + " element : ");
            arr[i] = sc.nextInt();
        }
        System.out.println("The Array is " + Arrays.toString(arr));
        int sum = 0 ;

        for(int j=0 ; j<n ; j++){
            sum = sum + arr[j];
        }
        System.out.println("The sum of element of Array is given by : " + sum);
    }
}
