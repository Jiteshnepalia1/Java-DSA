import java.util.Scanner;

public class Question11 {
    static void main() {
        // print the sum of all the numbers from 1 to n.

        Scanner sc = new Scanner(System.in);

        System.out.println("Printing sum of all the numbers from 1 to n");

        System.out.print("Enter the value of 'n': ");
        int n = sc.nextInt();

        int sum = 0;

        for (int i=1; i<=n; i++) sum += i;

        System.out.println("Sum of " + n + "th number is: " + sum);

    }
}