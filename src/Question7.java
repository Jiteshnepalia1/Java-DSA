import java.util.Scanner;

public class Question7 {
    static void main() {
        // print counting from n to 1.

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number: ");
        int n = sc.nextInt();

        for (int i=n; i>=1; i--) System.out.println(i);
    }
}