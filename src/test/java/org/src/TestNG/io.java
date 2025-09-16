package org.src.TestNG;

public class io {
    public static void main(String[] args) {
        String S="Hello World";
        String rev="";
       // String r= new StringBuilder(S).reverse().toString();
        //System.out.println(r);
       // for(int i=S.length()-1;i>=0;i--) {
         //rev= rev+S.charAt(i);


    //    }
      //  System.out.println(rev);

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
