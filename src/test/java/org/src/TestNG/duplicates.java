package org.src.TestNG;

public class duplicates {
    public static void main(String[] args) {

    String str = "my name is purna";
    int count = 0;
    /*char[] chars = str.toCharArray();
    for (int i=0; i<str.length();i++) {
        for(int j=i+1; j<str.length();j++) {
            if (chars[i] == chars[j]) {
                System.out.println(chars[j]);
                count++;
                break;
            }
        }


    }*/
        char[] chars= str.toCharArray();
        for(int i=0;i<str.length();i++){
            for(int j=i+1;j<str.length();j++){
                if(chars[i]==chars[j]){
                    System.out.println(chars[i]);
                    count++;break;

                }
            }
        }
}
}
