import java.util.Scanner;

public class Strings7 {
    /**
     * Converts all lowercase English letters in the given string to uppercase.
     * Characters that are not lowercase English letters remain unchanged.
     *
     * @param str the input string to convert
     * @return a new string with all lowercase English letters converted to uppercase
     */
    static String stringToUppercase(String str) {
        String emptyString = "";
        char ch;
        for (int i=0; i<str.length(); i++) {
            if ((((int)(str.charAt(i)) >=97) && ((int) (str.charAt(i))) <= 122)) {
                int character = (int) (str.charAt(i)) - 32;
                ch = (char) (character);
                emptyString = emptyString + ch;
            }
            else {
                emptyString = emptyString + str.charAt(i);
            }
        }
        return emptyString;
    }

    static void main(String[] args) {
        // convert string into uppercase without using method
        Scanner sc = new Scanner(System.in);

        // Taking input from user
        System.out.print("Enter the input string: ");
        String str = sc.nextLine();

        System.out.println("Orignal String -> " + str);
        System.out.println("Uppercase String -> " + stringToUppercase(str));

        sc.close();
    }
}
