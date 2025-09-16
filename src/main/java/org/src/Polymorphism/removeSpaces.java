package org.src.Polymorphism;

import java.sql.SQLOutput;

public class removeSpaces {
    public static void main(String[] args) {
        String S = "Hello World java";
        System.out.println(S);
        S = S.replaceAll("\\s", "");
        System.out.println(S);


    }
}


