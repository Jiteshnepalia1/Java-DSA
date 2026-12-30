import java.util.Scanner;

public class Pattern13 {
    static void main() {
        // Pattern13 Butterfly
        /*

        *             *
        * *         * *
        * * *     * * *
        * * * * * * * *
        * * * * * * * *
        * * *     * * *
        * *         * *
        *             *

        * */
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of rows: ");
        int n = sc.nextInt();

        // upper butterfly
        for (int row=1; row<=n; row++) {
            //  part1
            for (int col=1; col<=row; col++) {
                System.out.print("* ");
            }
            // part2
            for (int space=1; space<=2*(n-row); space++) {
                System.out.print("  ");
            }
            // part3
            for (int col=1; col<=row; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // lower butterfly
        for (int row=1; row<=n; row++) {
            // part4
            for (int col=1; col<=(n-row)+1; col++) {
                System.out.print("* ");
            }
            //part5
            for (int space=1; space<=(2*row)-2; space++) {
                System.out.print("  ");
            }
            // part6
            for (int col=1; col<=(n-row)+1; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
