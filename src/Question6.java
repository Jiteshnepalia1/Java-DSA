import java.util.Scanner;

public class Question6 {
    static void main() {
        // print counting from 1 to n.
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number: ");
        int n = sc.nextInt();

        for (int i=1; i<=n; i++) {
            System.out.println(i);
        }
    }
}