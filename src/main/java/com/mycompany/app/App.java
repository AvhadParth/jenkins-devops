package com.mycompany.app;

public class App {

    public static int calculate(int x) {
        return x * 10;
    }

    public static void printLength(String s) {
        System.out.println(s.length()); // intentional NPE risk
    }
}
