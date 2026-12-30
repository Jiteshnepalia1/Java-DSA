import java.util.Scanner;

public class Strings3 {
    static int StringVowelsCount(String str) {
        str = str.toLowerCase();
        int count = 0;
        for (int i=0; i<str.length(); i++) {
            if (str.charAt(i) == 'a' | str.charAt(i) == 'e' | str.charAt(i) == 'i' | str.charAt(i) == 'o' | str.charAt(i) == 'u') {
                count++;
            }
        }

        return count;
    }

    static void main(String[] args) {
        // count vowels in a string
        Scanner sc = new Scanner(System.in);

        // Taking input from user
        System.out.print("Enter the input string: ");
        String str = sc.nextLine();

        System.out.println("Number of vowels in string '" + str + "': " + StringVowelsCount(str));

        sc.close();
    }
}
