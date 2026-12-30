import java.util.Scanner;

public class Question8 {
    static void main() {
        // print the 10 multiples of n.

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number: ");
        int n = sc.nextInt();

        for (int i=1; i<=10; i++) {
            System.out.println(n + " X " + i + " = " + (n * i));
        }
    }
}