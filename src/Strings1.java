import java.util.Scanner;

public class Strings1 {

    static void printString(String str) {
        for (int i=0; i<str.length(); i++) {
            System.out.print(str.charAt(i) + " ");
        }
    }

    static void main(String[] args) {
        // print each character of a string
        Scanner sc = new Scanner(System.in);

        // Taking string input from user
        System.out.print("Enter the input string: ");
        String name = sc.next();
        printString(name);

        sc.close();
    }
}
