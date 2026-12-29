package com.example.demo421.service;

public class MaxMin {

    public static void main(String[] args) {

        int a[] = {98, 46, 257, 347, 248, 674, 467, 89};

        int max = a[0], min = a[0];

        for (int i : a) {
            if (i > max)
                max = i;

            if (i < min)
                min = i;
        }


        // old style
//        for (int i = 0; i < a.length; i++) {
//
//            if (a[i] > max)
//                max = a[i];
//
//            if (a[i] < min)
//                min = a[i];
//        }

        System.out.println("Max : " + max + " Min : " + min);

    }
}
