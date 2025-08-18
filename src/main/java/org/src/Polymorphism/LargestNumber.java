package org.src.Polymorphism;

public class LargestNumber {
    public static void main(String[] args) {
        int a[] = {10, 30, 50, 2, 5};
        int max = a[0];
        for (int i = 1; i < a.length; i++) {
            if (a[i] > max) {
                max = a[i];
            }
        }
        System.out.println(max);
    }
}
