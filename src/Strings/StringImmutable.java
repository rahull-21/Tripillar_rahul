package Strings;

public class StringImmutable {
    public static void main(String[] args) {
        String s1 = "namsakara bro";
        System.out.println(s1);
        s1.concat("hellloo");

        String s3 = s1.concat("o");
        System.out.println(s1);
        System.out.println(s3);
    }
}
