package org.src.Polymorphism;

public class Reverse {
    public static void main(String[] Args) {
        String S = "Hello";
        String reverse = new StringBuilder(S).reverse().toString();
        System.out.println(reverse
        );
        String reversed = "";
        for (int i = S.length() - 1; i >= 0; i--) {
            reversed += S.charAt(i);
        }

        System.out.println("Reversed String: " + reversed);
    }
}
