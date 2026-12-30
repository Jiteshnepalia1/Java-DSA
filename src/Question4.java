import java.util.Scanner;

public class Question4 {
    static void main() {
        // Take input a uppercase character and print its lowercase version.

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a uppercase character: ");
        char ch = sc.next().charAt(0);

        char lower = (char) (ch + 32);

        System.out.println("Lowercase character: " + lower);
    }
}