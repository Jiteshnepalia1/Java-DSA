import java.util.Scanner;

public class Strings6 {
    /**
     * Counts the consonants in the given string.
     * Converts the string to lowercase and removes leading and trailing spaces
     * before counting characters that are not vowels or spaces.
     *
     * @param str the input string whose consonants are to be counted
     * @return the number of consonants in the string
     */
    static int countConsonants(String str) {
        str = str.toLowerCase();
        str = str.trim();
        System.out.println(str);
        int count = 0;
        for (int i=0; i<str.length(); i++) {
            if (str.charAt(i) != 'a' && str.charAt(i) != 'e' && str.charAt(i) != 'i' && str.charAt(i) != 'o' && str.charAt(i) != 'u' && str.charAt(i) != ' ') {
                count++;
            }
        }
        return count;
    }

    static void main(String[] args) {
        // Count consonants in a string
        Scanner sc = new Scanner(System.in);

        // Taking input from user
        System.out.print("Enter the input: ");
        String str = sc.nextLine();
        System.out.println("Total consonants in a input string: " + countConsonants(str));

        sc.close();
    }
}
