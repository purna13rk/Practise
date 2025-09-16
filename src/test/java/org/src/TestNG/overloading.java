package org.src.TestNG;

public class overloading {
    public static void main(int args) {
        System.out.println("Hello");}

    public static void main(double args) {
        System.out.println("Hello1");

    }

    public static void main(String[] args) {
        main( 5);
        main(3.45);
    }

    }

