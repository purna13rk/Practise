package Arrays;

import java.sql.SQLOutput;

public class ClassArray {


    public static void main(String[] args) {
        int i[] = new int[5];
        // int j[]={10,20,30,40,50};
        i[0] = 1;
        i[1] = 2;
        i[2] = 3;
        i[2] = 6;
        try {
            System.out.println(i[2]);
            for (int j = 0; j < i.length; j++) {
                System.out.println(i[j]);
            }
        } catch (Exception e) {
            System.out.println(e.toString());
            throw e;
        }
    }
}
