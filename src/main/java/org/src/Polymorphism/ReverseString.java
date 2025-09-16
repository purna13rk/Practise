package org.src.Polymorphism;

import net.bytebuddy.agent.builder.AgentBuilder;

public class ReverseString {

    public static void main(String[] args) {
        String S = "Hello Welcome to Java";
        //  String Reverse = new StringBuilder(S).reverse().toString();
        //  System.out.println(Reverse);
        String[] words = S.split(" ");
        String RevereString = "";
        for (String w : words) {
            String rword = "";

            for (int i = w.length() - 1; i >= 0; i--) {
                rword = rword + w.charAt(i);

            }
            RevereString = RevereString + rword + " ";
        }
        System.out.println(RevereString);


    }

}
