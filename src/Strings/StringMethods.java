package Strings;

public class StringMethods {
    public static void main(String[] args) {
        String s1= "Java programming";
        String s2 = new String("Java Programming");

        System.out.println("Original String: "+ s1);
        System.out.println("Length: " + s1.length());
        //Length()

        System.out.println("Character at index 2: "+ s1.charAt(2));
        //touppercase() tolowecase()
        System.out.println("Uppercase:" + s1.toUpperCase());
        System.out.println("LowerCase:"+ s1.toLowerCase());

        //equals() and ==
        System.out.println("Using ==" + (s1==s2));  //if mem are same or not
        System.out.println("Using equals():" + s1.equals(s2));

        //compareTo() -> Lexicograghical_COMPARISON ()
        System.out.println("CompareTo():" + s1.compareTo(s2));

        //Substring()
        System.out.println("SubString 0 to 4 :" + s1.substring(0,4));

        //contain()
        System.out.println("Contains 'Program': " + s1.contains("Program"));

        //IndexOf()
        System.out.println("IndexOf 'a': " + s1.indexOf("a"));

        //replace()
        System.out.println("Replace java to python:" + s1.replace("Java","Phyton"));

        //trip()
        String s3 = "      Hello World     ";
        System.out.println("Before Trim :" + s3);
        System.out.println("After Trim :" +s3.trim());

        //concat()
        System.out.println("Concat:" + s1.concat("Language"));

        //isEmpty()
        String s4="";
        System.out.println("Is Empty: "+s4.isEmpty());

        //Split()
        String sentence = "Java is a Programming Language";
        String[] arr = sentence.split(" ");

        for(String i : arr ){
            System.out.println(i);
        }

    }

}
