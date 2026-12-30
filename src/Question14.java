import java.util.Scanner;

public class Question14 {

    static int sum(int A, int B) {
        return A + B;
    }

    static void main(String[] args) {
        // create a method add (int A, int B) that returns the sum
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the value of 1st number: ");
        int a = sc.nextInt();

        System.out.print("Enter the value of 2nd number: ");
        int b = sc.nextInt();

        System.out.println("Sum of " + a + " and " + b + " is: " + sum(a, b));
    }
}
