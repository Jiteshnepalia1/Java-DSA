import java.util.Scanner;

public class Pattern18 {
    static void main() {
        // Pattern18 hour glass pattern
        /*

        * * * * * * *
          * * * * *
            * * *
              *
            * * *
          * * * * *
        * * * * * * *

        * */
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of rows: ");
        int n = sc.nextInt();

        //Part1 inverted pyramid
        for (int row=1; row<n; row++) {
            for (int space=1; space<=row-1; space++) {
                System.out.print("  ");
            }
            for (int col=1; col<=(2*n)-row-(row-1); col++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // part2 straight pyramid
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
