import java.util.Scanner;

public class Practice {
    static void printString(String str) {
        System.out.print("Printing the string characters: ");
        for (int i=0; i<str.length(); i++) System.out.print(str.charAt(i) + " ");
    }

    static int countStrLen(String str) {
        char[] ch = str.toCharArray();

        int i = 0;

        while (i<=ch.length-1) {
            i++;
        }

        return i;
    }

    static int countVowels(String str) {
        str = str.toLowerCase();
        int count=0;
        int i = 0;
        while (i<str.length()) {
            if (str.charAt(i) == 'a' || str.charAt(i) == 'e' || str.charAt(i) == 'i' || str.charAt(i) == 'o' || str.charAt(i) == 'u')
                count++;

            i++;
        }

        return count;
    }

    static String reverseString(String str) {
        String revString = "";

        for (int i=(str.length())-1; i>=0; i--) {
            revString += str.charAt(i);
        }

        return revString;
    }

    static void checkPalindrome(String str) {
        String reverseString = reverseString(str);

        for (int i=0; i<str.length(); i++) {
            if (str.charAt(i) != reverseString.charAt(i)) {
                System.out.println("String is not Palindrome");
                return;
            }
        }
        System.out.println("String is Palindrome");
    }

    static int countConsonants(String str) {
        int count=0;

        for (int i=0; i<str.length(); i++) {
            if (str.charAt(i) != 'a' && str.charAt(i) != 'e' && str.charAt(i) != 'i' && str.charAt(i) != 'o' && str.charAt(i) != 'u')
                count++;
        }

        return count;
    }

    static String convertUpperCase(String str) {
        str = str.toLowerCase();

        String upperCaseString = "";

        for (int i=0; i<str.length(); i++) {
            upperCaseString += (char) ((int) (str.charAt(i)) - 32);
        }

        return upperCaseString;
    }

    static String customTrim(String str) {
        String emptyString = "";

        for (int i=0; i<str.length(); i++) {
            if (str.charAt(i) != ' ') emptyString += str.charAt(i);
        }

        return emptyString;
    }

    static void frequencyCount(String str) {
        str = customTrim(str);
        int[] freq = new int[256];

        for (int i=0; i<str.length(); i++) {
            freq[str.charAt(i)]++;
        }

        for (int i=0; i<str.length(); i++) {
            char ch = str.charAt(i);

            if (freq[ch] != 0) {
                System.out.println(ch + " = " + freq[ch]);
                freq[ch] = 0;
            }
        }

    }

    static boolean checkStringContainsOnlyDigits(String str) {
        if (str.isEmpty()) return false;
        else {
            for (int i=0; i<str.length(); i++) {
                if (str.charAt(i) < '0' || str.charAt(i) > '9')
                    return false;
            }
        }

        return true;
    }

    static int countWordsInString(String str) {
        if (str.isEmpty()) return 0;
        else {
            String[] words = str.split(" ");

            int count = 0;

            for (int i=0; i<words.length; i++) {
                count++;
            }

            return count;
        }
    }

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the input string: ");
        String name = sc.nextLine();

        printString(name);

        System.out.println();

        System.out.println("Lenght of the string: " + countStrLen(name));

        System.out.println("Number of vowels in string: " + countVowels(name));

        System.out.println("String: " + name);
        System.out.println("Reverse String: " + reverseString(name));

        checkPalindrome(name);

        System.out.println("Number of Consonants in string: " + countConsonants(name));

        System.out.println("String: " + name);
        System.out.println("Upper Case String: " + convertUpperCase(name));

        frequencyCount(name);

        if (checkStringContainsOnlyDigits(name)) {
            System.out.println("Yes give string " + name + " consist only digit");
        }
        else {
            System.out.println("Yes given string " + name + " not only contain digit");
        }

        System.out.println("Number of words in a sentence: " + countWordsInString(name));

        sc.close();




    }
}
