public class Strings {
    public static void main(String[] args) {
        String S = "Hello";
        S = S.concat(" Java");
        System.out.println(S);
        System.out.println(S);
        String s1 = "Hello";
        String s2 = new String("Hello");
        String s3 = "Hello";
        System.out.println(s1.equals(s2));
        System.out.println(s1 == s2);
        System.out.println(s2 == s3);
        System.out.println(s1 == s3);
    }
}
