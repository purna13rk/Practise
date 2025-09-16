package org.src.Polymorphism;

public class Palindrome {
    public static void main(String[] args) {
        String S= "madam";
        String Rev= "";
        for (int i=S.length()-1; i>=0; i--){
            Rev= Rev+S.charAt(i);
        }
        System.out.println(Rev);
        System.out.println(S.equals(Rev));
    }
}
