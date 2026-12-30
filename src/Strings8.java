import java.util.Scanner;

public class Strings8 {

    static String customTrim(String str) {
        String emptyString = "";
        for (int i=0; i<str.length(); i++) {
            if (str.charAt(i) != ' ') {
                emptyString += str.charAt(i);
            }
        }

        return emptyString;
    }

    static void frequencyOfCharacters(String str) {
        str = customTrim(str);
        int[] freq = new int[256];

        for (int i=0; i<str.length(); i++) {
            freq[str.charAt(i)]++;
        }

        for (int i=0; i<str.length(); i++) {
            char ch = str.charAt(i);

            if (freq[ch] !=0) {
                System.out.println(ch + " = " + freq[ch]);
                freq[ch] = 0;
            }
        }
    }

    static void main(String[] args) {
        // Find the Frequency of a characters in a string
        Scanner sc = new Scanner(System.in);

        // Taking input from user
        System.out.print("Taking input string:  ");
        String str = sc.nextLine();

        System.out.println("Orignal String: " + str);

//        str = customTrim(str);

        frequencyOfCharacters(str);

        sc.close();
    }
}
