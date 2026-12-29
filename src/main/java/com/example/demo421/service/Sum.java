package com.example.demo421.service;

public class Sum {

    public static void main(String[] args){

        int a[] = { 14, 16, 246, 68, 37, 97, 65};

        int sum = 0;

        for (int i:a) {
            sum = sum +i;
        }

        System.out.println(sum);
        System.out.println("Average : " + sum/a.length);

    }
}
