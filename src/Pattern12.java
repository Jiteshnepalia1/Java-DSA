import java.util.Scanner;

public class Pattern12 {
    static void main() {
        // Pattern12 Hollow diamond
        /*
            *
          *   *
        *       *
      *           *
        *       *
          *   *
            *
        * */
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of rows: ");
        int n = sc.nextInt();

        // upper hollow pyramid
        for (int row=1; row<=n; row++) {
            for (int space=1; space<=n-row; space++) {
                System.out.print("  ");
            }
            if (row==1) {
                for (int col=1; col<=(2*row)-1; col++) {
                    System.out.print("* ");
                }
            }
            else {
                System.out.print("* ");
                for (int space=1; space<=(2*row)-3; space++) {
                    System.out.print("  ");
                }
                System.out.print("* ");
            }
            System.out.println();
        }

        // lower hollow pyramid
        for (int row=1; row<=(n-1); row++) {
            for (int space=1; space<=row;  space++) {
                System.out.print("  ");
            }
            if (row==(n-1)) {
                System.out.print("* ");
            }
            else {
                System.out.print("* ");
                for (int space=1; space<=2*(n-row)-3; space++) {
                    System.out.print("  ");
                }
                System.out.print("* ");
            }
            System.out.println();
        }

    }
}
