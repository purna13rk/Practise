package org.src.Polymorphism;

import java.sql.SQLOutput;

public class Reverse {
    public static void main(String[] Args) {
  String S= "Hello";
  String Reverse= "";
  String reverse= new StringBuffer(S).reverse().toString();
        System.out.println(reverse);
    for (int i=S.length()-1; i>=0; i--)  {
        Reverse= Reverse+ S.charAt(i);

        }
        System.out.println(Reverse);
}}
