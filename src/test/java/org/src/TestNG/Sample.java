package org.src.TestNG;

public class Sample {
    public static void main(String[] args) {
        String S= "MadaM";
        String rev= new StringBuilder(S).reverse().toString();
        System.out.println(rev.equals(S));
        int[] A= {1,3,60,89,8,5,4,3};
        int max=A[0];
        for (int i=1;i<A.length;i++){
            if(A[i]>max){
                max=A[i];
            }

        }
        System.out.println(max);
    }
}
