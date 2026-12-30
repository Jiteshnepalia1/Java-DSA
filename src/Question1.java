import java.util.Scanner;

public class Question1 {
    static void main() {
        // Take age input and print if he/she is eligible to vote or not.

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        if (age > 18) {
            System.out.println("Yes you are eligible to vote");
        }
        else {
            System.out.println("No you are not eligible to vote");
        }
    }
}