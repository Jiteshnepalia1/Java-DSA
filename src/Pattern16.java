import java.util.Scanner;

public class Pattern16 {
    static void main() {
        // Pattern16  Alphabetic right-angled triangle
        /*

        A
        A B
        A B C
        A B C D
        A B C D E

        * */
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of rows: ");
        int n = sc.nextInt();

        for (int row=1; row<=n; row++) {
            for (int col=1; col<=row; col++) {
                System.out.print((char) (col + 64) + " ");
            }
            System.out.println();
        }
    }
}
