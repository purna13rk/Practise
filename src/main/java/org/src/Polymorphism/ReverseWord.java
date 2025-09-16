package org.src.Polymorphism;

public class ReverseWord {
    public static void main(String[] args) {
        String arr="Hello World";
       String rev= new StringBuilder(arr).reverse().toString();
        System.out.println(rev);
        String a1= "NitiN";
        String rev1= new StringBuilder(a1).reverse().toString();
        System.out.println(a1.equals(rev1));
        int[] str= {1,3,9,10,25,5,7};
        int max= str[0];
        int min= str[0];
        for (int i=1; i<str.length;i++){
            if(str[i]>max){
                max=str[i];
            }
           if(str[i]<min){
               min=str[i];
           }
        }
        System.out.println(max);
        System.out.println(min);
    }
}
