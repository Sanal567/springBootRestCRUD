package com.example.demo421.service;

public class SecondMaximum {
    public static void main(String[] args){

        int[] a = {14, 68, 43, 28, 478, 368, 468, 460};

        int max = a[0], secondMax = a[0];

        for (int j : a) {
            if (j > secondMax) {
                secondMax = j;

                if (max < secondMax) {
                    int temp = secondMax;
                    secondMax = max;
                    max = temp;
                }

            }
        }

        System.out.print("Max : " + max + " Sec max : " + secondMax);

    }
}
