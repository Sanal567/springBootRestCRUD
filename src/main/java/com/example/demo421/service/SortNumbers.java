package com.example.demo421.service;

import java.util.Arrays;

public class SortNumbers {

    public static void main(String[] args) {
        int[] a = {24, 46, 36, 78, 38, 888, 64, 39};
        int temp = 0;

        for (int i = 0; i < (a.length-1); i++) {
            for (int j = 0; j < (a.length-1); j++) {
                if (a[j] > a[j+1]) {
                    temp = a[j+1];
                    a[j+1] = a[j];
                    a[j] = temp;
                }

            }
        }

        System.out.println("Sorted array");
        Arrays.stream(a).forEach(n-> System.out.print(n + " "));

    }
}
