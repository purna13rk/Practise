package org.src.Polymorphism;

public class prime {
    public static void main(String[] args) {
        int n1 = 7;   // number to check
        int m = n1 / 2;
        int flag = 0; // assume prime initially

        for (int i = 2; i <= m; i++) {
            if (n1 % i == 0) {
                System.out.println(n1 + " is not a prime number");
                flag = 1;
                break;
            }
        }

        if (flag == 0) {
            System.out.println(n1 + " is a prime number");
        }
    }
}

