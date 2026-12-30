import java.util.Scanner;

public class Pattern4 {
    static void main() {
        // Pattern4 Solide Rombus
        /*

                 * * * * *
               * * * * *
             * * * * *
           * * * * *
         * * * * *

         * */

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of rows: ");
        int n = sc.nextInt();

        for (int row=1; row<=n; row++) {
            // for each row -> spaces

            // spaces
            for (int col=1; col<=n-row; col++) {
                System.out.print(" ");
            }
            //stars
            for (int col=1; col<=n; col++) {
                System.out.print("* ");
            }
            // move to next row 
            System.out.println();
        }

    }
}