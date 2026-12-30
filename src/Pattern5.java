import java.util.Scanner;

public class Pattern5 {
    static void main() {
        // Pattern5 inverted right angle triangle
        /*

         * * * * *
         * * * *
         * * *
         * *
         *

         * */
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of rows: ");
        int n = sc.nextInt();

        for (int row=1; row<=n; row++) {
            for (int col=1; col<=(n- row + 1); col++) {
                System.out.print("* ");
            }
            System.out.println();
        }

    }
}