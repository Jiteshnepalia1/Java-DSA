import java.util.Scanner;

public class Pattern14 {
    static void main() {
        // Pattern14 Number right-angle Triangle
        /*

        1
        1 2
        1 2 3
        1 2 3 4
        1 2 3 4 5

        * */
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of rows: ");
        int n = sc.nextInt();

        for (int row=1; row<=n; row++) {
            for (int col=1; col<=row; col++) {
                System.out.print(col + " ");
            }
            System.out.println();
        }
    }
}
