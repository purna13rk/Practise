package org.src.TestNG;

import java.util.Arrays;

public class ai {
    public static void main(String[] args) {
        int num=10, a = 0,b=0, c =1;
        String A="Hello";
        String B= new String("Hello");
        System.out.println(A==B);

        for (int i=0; i<num; i++) {
            a = b;
            b = c;
            c = a+b;
            System.out.println(a);    //if you want to print on the same line, use print()
        }
        String str= "My name is Purna";
        String [] words= str.split("");
        String revS="";
        for(String w: words){
            String rword= new StringBuilder(w).reverse().toString();
           // for(int i=w.length()-1;i>=0;i--){
               // rword= rword+ w.charAt(i);
            System.out.println(rword);
            //revS=revS+rword+"";
           // System.out.println(revS);
            }
        //System.out.println(revS);
        }

    }

