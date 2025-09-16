package org.src.TestNG;

public class se {
    public static void main(String[] args) {
        int a[]={10,20,55,100,90};
        int second=0;
        int lar=0;
        for (int i=0;i<a.length;i++){
            if(a[i]>lar){
                second=lar;
                lar=a[i];

            }
            else if(a[i]>second) {
                second=a[i];
            }

        }
        System.out.println(second);
    }
}
