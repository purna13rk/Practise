package org.src.Polymorphism;

public class anag {
    public static void main(String[] args) {
       String S= "Hello";
       String Rev= "";
       for(int i= S.length()-1;i>=0;i--){
           Rev= Rev+S.charAt(i);
           String S1="hello";
           String rev= new StringBuilder(S1).reverse().toString();
           System.out.println(rev);

       }

       int x=10;
       int y=20;
       int temp;
       temp=x;
       x=y;
       y=temp;

       System.out.println(x);
        System.out.println(y);
        System.out.println(Rev);


    }
}
