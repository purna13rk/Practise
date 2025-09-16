import org.testng.reporters.AbstractXmlReporter;

public class reverse {
    public static void main(String[] args) {
        String S= "Hello World is India";

        int[] A={11,4,5,8,9,2,6};
        int max=A[0];
        int min=A[0];
        String rev= new StringBuilder(S).reverse().toString();
        System.out.println(rev);
        String Reverse="";
        for(int i=S.length()-1;i>=0;i--){
            Reverse+=S.charAt(i);
        }
        System.out.println(Reverse);


        for(int i=1;i<A.length;i++){
            if(A[i]>max){
                max=A[i];
            }
            if(A[i]<min){
                min=A[i];
            }
        }
        System.out.println(max);
        System.out.println(min);


                }
            }

