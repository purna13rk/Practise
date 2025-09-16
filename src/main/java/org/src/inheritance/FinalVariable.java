package org.src.inheritance;

public class FinalVariable {


    public static void main(String[] args) {
        FinalVariable finalVariable = new FinalVariable();
        finalVariable.final1();


    }

    public void final1() {
        System.out.println("Final1");
        final2();
    }

    final void final2() {
        System.out.println("Final2");
    }
}
