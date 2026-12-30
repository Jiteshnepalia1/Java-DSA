import java.util.Scanner;

public class Question3 {
    static void main() {
        // Take input a lowercase character and print its uppercase version.
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a lowercase character: ");
        char ch = sc.next().charAt(0);

        char upper = (char) (ch - 32);
        System.out.println("Uppercase character: " + upper);

    }
}