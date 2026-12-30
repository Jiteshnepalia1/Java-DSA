import java.util.Scanner;

public class Pattern6 {
    static void main() {
        // Pattern6 solide pyramid pattern
        /*

                 *
               * * *
             * * * * *
           * * * * * * *
         * * * * * * * * *

         * */

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of rows: ");
        int n = sc.nextInt();

        for (int row=1; row<=n; row++) {
            for (int space=1; space<=n-row; space++) {
                System.out.print("  ");
            }
            for (int col=1; col<=(2*row)-1; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }


    }
}