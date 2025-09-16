package org.src.TestNG;

import org.apache.poi.ss.formula.atp.Switch;

public class trail {
    public static void main(String[] args) {
      //  int i=256;
       String S1= "Hello";
       String S2= new String("Hello");
       String S3="Hello";
        System.out.println(S1==S2);
        System.out.println(S1.equals(S2));
        System.out.println(S1==S3);
        System.out.println(S1.equals(S3));

        int a= 2;
       // byte b= (byte)a;
        //float f=0.0f;
       // int ab= (int) f;
      //  Integer c= 42;
       /* Integer integerValue = 42; // Wrapper class
        int intValue = integerValue.intValue(); // Explicit conversion
        System.out.println(intValue);*/
        int x=3;
        switch (x){
            case 1:
                System.out.println(1);
                break;
            case 2:
                System.out.println(2);
                break;
            case 3:
                System.out.println(3);
                break;
            case 4:
                System.out.println(4);
                break;
            case 5:
                System.out.println(5);
                break;

        }
    }
}
