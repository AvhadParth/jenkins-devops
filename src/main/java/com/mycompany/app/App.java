package com.mycompany.app;

public class App {

    // BUG: Null pointer possibility
    public static void printLength(String str) {
        System.out.println(str.length()); // SonarQube will flag this
    }

    // CODE SMELL: Magic number + useless condition
    public static int calculate(int a) {
        if (a == 10) {
            return 10;
        }
        return a * 10; // magic number
    }

    // BUG: Infinite loop possibility
    public static void loopForever() {
        while (true) {
            System.out.println("Running...");
        }
    }

    public static void main(String[] args) {
        printLength(null); // definite bug
        calculate(5);
    }
}
