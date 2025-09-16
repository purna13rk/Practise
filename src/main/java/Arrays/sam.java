package Arrays;

public class sam {
    public static void main(String[] args) {
        String s="Hello World";
        String rev="";
        char[] try1= s.toCharArray();
        for(int i=try1.length-1;i>=0;i--){
            System.out.println(try1[i]);
        }
        for(int i= s.length()-1;i>=0;i--){
          rev+=s.charAt(i);
        }
        System.out.println(rev);
        s=s.replaceAll("\\s","");
        System.out.println(s);
    }
}
