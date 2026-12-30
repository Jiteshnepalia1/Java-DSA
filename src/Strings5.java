import java.util.Scanner;

public class Strings5 {
    /**
     * This function takes string str as input and prints the reverse of string.
     * <br>
     * <br>
     * Does not return anything.
     */
    static void stringReverse(String str) {
        for (int i=(str.length())-1; i>=0; i--) {
            System.out.print(str.charAt(i));
        }
    }

    /**
     * This function takes String 'str' as input.
     * <br>
     * <br>
     * It consist 'reverseString' as an empty string.
     * <br>
     * <br>
     * Then it reverse string 'str' and store it in a 'reverseString' using concatenation
     * <br>
     * <br>
     * Then it consist boolean checkPalindrome variable in that we calculate 'str.equalsIgnoreCase(reverseString)'
     * <br>
     * <br>
     * Then it return chekPalindrome*/
    static  boolean StringIsPalindrome(String str) {
        String reverseString = "";

        for (int i=(str.length())-1; i>=0; i--) {
            char ch = str.charAt(i);
            reverseString = reverseString + ch;
        }

        boolean checkPalindrome = str.equalsIgnoreCase(reverseString);

        return checkPalindrome;
    }

    static void main(String[] args) {
        // Check string is a palindrome or not
        Scanner sc = new Scanner(System.in);

        // Taking input from user
        System.out.print("Enter the input string: ");
        String str = sc.nextLine();

        if (StringIsPalindrome(str)) {
            System.out.println("Given String -> " + str);
            System.out.print("Reverse String -> "); stringReverse(str);

            System.out.println();
            System.out.println("So given String is Palindrome");
        }
        else {
            System.out.println("Given String -> " + str);
            System.out.print("Reverse String -> "); stringReverse(str);

            System.out.println();
            System.out.println("So given String is not Palindrome");
        }

        sc.close();
    }
}
