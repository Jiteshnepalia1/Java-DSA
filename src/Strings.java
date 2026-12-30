import java.util.Scanner;

public class Strings {
    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

//        creating strings
        String firstName = "Jitesh";
        String lastName = new String("Nepalia");

        // printing the strings
        System.out.println(firstName + " " + lastName);

//        Accessing the array characters
//        System.out.println(firstName[0]); // not allowed in strings.

//        String is a class so in string we have string methods.
//        1. lenght() method
//        print the lenth of string
        System.out.println("Length of first name: "+firstName.length());

//        2. CharAt() method
//        it returns the character present at index of string
        System.out.println("Char at 0th index of firstName string: " + firstName.charAt(0));

//        Strings is immutable
//        After creating string we can't change it
//        String name = "Rana";

//        name[0] = "B"; // error

//        name = "Bana";
//
//        System.out.println(name);

//        comparing Strings
//        We can compair strings using three ways '=='operator, .equals() Method, and .equalsIgnoreCase
        String name1 = "Love";
        String name2 = "Love";
        if (name1 == name2)
            System.out.println("Both strings are equal");
        else
            System.out.println("Both strings are not equal");

        if (name1.equals(name2))
            System.out.println("Both strings are equal");
        else
            System.out.println("Both strings are not equal");

        if (name1.equalsIgnoreCase(name2))
            System.out.println("Both strings are equal");
        else
            System.out.println("Both strings are not equal");

//        String input
        System.out.println("Provide the string content: ");

//        String str1 = sc.nextLine();
//        System.out.println("Value of nextLine: " + str1);
//
//        System.out.println("Provide the string content: ");
//
//        String str2 = sc.next();
//        System.out.println("Value of next: " + str2);

//        Common String Methods

        String str = "Babbar";

        System.out.println("Length of str: " + str.length());

        System.out.println("Char at 0th index in str: " + str.charAt(0));

        String name = "BABBAR";
        System.out.println("Comparing the string using .equals(): " + str.equals(name));

        System.out.println("Comparing the string using .equalsIgnorCase(): " + str.equalsIgnoreCase(name));

        // empty -> length = 0
        // blank -> empty or sirf space h string

        String emptyStr = "  ";

        System.out.println("Checking that length of string is empty?: " + emptyStr.isEmpty());

        System.out.println("Checking that lenght of string is empty?: " + emptyStr.isBlank());

        // trim -> use to remove space from the string
        String name3 = " Love     ";

        System.out.println("Length of name3: " + name3.length());

        System.out.println("Length after trim: " + name3.trim().length());

        // converting string into upper and lower case
        String name4 = "love";

        System.out.println("String befoe upperCase: " + name4);
        System.out.println("String after upperCase: " + name4.toUpperCase());

        String name5 = "LOVe";

        System.out.println("String before  lowerCase: " + name5);
        System.out.println("String after lowerCase: " + name5.toLowerCase());

        // Substring and Contains
        String sentence = "My Name is Jitesh Nepalia";

        // to get the subString of the sentence

        //Substring
        // beginIndex -> 3 -> inclusive
        // endIndex -> 7 -> exclusive
        System.out.println(sentence.substring(3, 7));

        // contains
        System.out.println("String contains 'Jitesh': " + sentence.contains("Jitesh"));

        // valueOf() Method
        // To convert any type of  data in astring we use valueOf() method

        int num = 5123;
        String str3 = String.valueOf(num);
        System.out.println("Converting integer 5123 to str '5123': " + str3);

        String name6 = "Jitesh Nepalia";

        // startsWith() method
        System.out.println(name6.startsWith("Jitesh"));

        // endsWith() method
        System.out.println(name6.endsWith("lia"));

        // .toCharArray() Method
        // it is used to convert our string into char array

        String name7 = "Nepalia";
        char[] ch = name7.toCharArray();

        for (char character: ch) System.out.print(character + " ");

        System.out.println();

        // split() method -> oputput -> String array
        // it is used to split(Break) the string into new sub string on the basic of some criteria / delemater / Regular Expression
        String input = "My, name, is, love, babber";
        String[] words = input.split(",");

        for (String str4: words) System.out.print(str4 + " ");

        System.out.println();

        // replace(char oldChar, char newChar) method
        // it is used to replace all the old string character occurances form the new string character
        String name8 = "babber";
        name8 = name8.replace('b', 'l');
        System.out.println(name8);













    }
}
