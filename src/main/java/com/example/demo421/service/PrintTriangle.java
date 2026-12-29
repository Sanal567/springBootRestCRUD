package com.example.demo421.service;

public class PrintTriangle {

    public static void main(String[] args) {

        System.out.println("Tri-angle");

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j <= i; j++)
                System.out.print("*");

            System.out.println();
        }

        System.out.println("Revesre");

        for (int i = 5; i > 0; i--) {
            for (int j = 0; j < i; j++)
                System.out.print("X");

            System.out.println();

        }


    }
}
