import java.util.Scanner;

public class Strings9 {
    static String customTrim(String str) {
        String emptyString = "";
        for (int i=0; i<str.length(); i++) {
            if (str.charAt(i) != ' ') {
                emptyString += str.charAt(i);
            }
        }

        return emptyString;
    }
    static void main(String[] args) {
        // remove all the spaces from the string
        Scanner sc = new Scanner(System.in);

        // Taking inout from the user
        System.out.print("Enter the input string: ");
        String str = sc.nextLine();

        System.out.println("Orignal String: " + str);
        System.out.println("Trim String: " + customTrim(str));

        sc.close();
    }
}
