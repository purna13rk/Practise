package org.src.Polymorphism;

public class pali {
    public static void main(String[] args) {
        String S= "NITIN";
        String Rev= new StringBuilder(S).reverse().toString();
        System.out.println(Rev.equals(S));

    }
}
