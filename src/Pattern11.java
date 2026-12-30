import java.util.Scanner;

public class Pattern11 {
    static void main() {
        // Pattern11 Soild diamond
        /*
              *
            * * *
          * * * * *
        * * * * * * *
          * * * * *
            * * *
              *
        * */
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of rows: ");
        int n = sc.nextInt();

        int m = n - 1;

        // upper solid pyramid
        for (int row=1; row<=n; row++) {
            for (int space=1; space<=n-row; space++) {
                System.out.print("  ");
            }
            for (int col=1; col<=(2*row)-1; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // lower solid pyramid
        for (int row=1; row<=m; row++) {
            System.out.print("  ");
            for (int space=1; space<=row-1; space++) {
                System.out.print("  ");
            }
            for (int col=1; col<=(2*m)-row-(row-1); col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
