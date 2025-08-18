package org.src.javaBasics;

import jdk.dynalink.beans.StaticClass;

public class Constructor {

    int a = 10;
    int b = 20;
    String b1 = "Hello";

    public Constructor(int a, int b) {
        System.out.println(a + b);

    }

    public static void main(String[] Args) {
        Constructor construct = new Constructor(10, 20);
        System.out.println(construct.a);
        System.out.println(construct.b1);
        //Constructor constructor1= new Constructor(10,20);
    }

    public void sum(int a, int b) {
        System.out.println(a + b);
    }
}
