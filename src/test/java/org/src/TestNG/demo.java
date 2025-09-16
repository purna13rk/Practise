package org.src.TestNG;

public class demo {
    int rollno;
    String name;
    int marks;
    public static void sample(){
        System.out.println("Hello");
    }
    public int add(int a,int b){
        return a+b;
    }


    public int add(int a,int b, int c){
        return a+b+c;
    }

    public int add(int a){
        return a;
    }


    public static void main(String[] args) {
       demo d=new demo();
        demo.sample();
        d.add(5);
        System.out.println(d.add(5));
        d.add(4,5);
        System.out.println(d.add(4,5));
        d.add(5,6,7);
        System.out.println(d.add(4,6,9));
        int num[]={5,4,3,8,0};
        int num1[]=new int[5];
        num1[0]=1;
        num1[1]=5;
        num1[2]=6;

        System.out.println(num[2]);
        for(int i=0;i<num1.length;i++){
            System.out.println(num1[i]);
        }
        int num2[][]= new int[3][4];
        int num3[][]= new int[3][];
                num3[0]= new int[1];
                num3[1] = new int[2];
                num3[2]= new int[3];
        for(int i=0;i<3;i++) {
            for (int j = 0; j < 4; j++) {
                // System.out.print(num2[i][j] +" ");
                num2[i][j] = (int) (Math.random() * 10);
                System.out.print(num2[i][j] + " ");
            }
            System.out.println();
        }
            System.out.println("New Line");
            for(int n[]:num3){
                for(int m:n){
                    System.out.print(m +" ");

                }
                System.out.println();
                demo d1= new demo();
                d1.rollno=1;
                d1.name="purna";
                d1.rollno=01;


                demo d2= new demo();
                d2.rollno=2;
                d2.name="purna2";
                d2.rollno=02;

                demo d3= new demo();
                d3.rollno=3;
                d3.name="purna3";
                d3.rollno=03;

                demo da[]= new demo[3];
                da[0]=d1;
                da[1]=d2;
                da[2]=d3;

                for(demo df:da){
                    System.out.println(df.name +":" +df.rollno +":"+df.marks);
                }
             String S= "Hello";
                String S1="Hello";
                        String S2= new String("Hello");
                System.out.println(S==S1);
                System.out.println(S.equals(S1));
                System.out.println(S==S2);
        }

    }
}
