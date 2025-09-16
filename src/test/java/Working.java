public class Working {

    String name;
    int roll;
   static double marks;

    public static void main(String[] args) {
        String S= "Hello";
        System.out.println(S +" " +"Reddy");
        StringBuffer s= new StringBuffer();
        System.out.println(s.capacity());
        Working w= new Working();
        w.name="Hello";
        w.roll=1;
        Working.marks=1.5;

        Working w1= new Working();
        w1.name="R";
        w1.roll=2;
       // w1.marks=1.8;

        System.out.println(Working.marks);

    }

}
