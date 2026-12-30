import java.util.Scanner;

public class Pattern10 {
    static void main() {
        // Pattern10 Hollow Pyramid pattern
        /*
                 *
               *   *
             *       *
           *           *
         * * * * * * * * *
         * */
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of rows: ");
        int n = sc.nextInt();

        for (int row=1;  row<=n; row++) {
            for (int space=1;  space<=(n-row); space++) {
                System.out.print("  ");
            }
            if (row==1 || row==n) {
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
    }
}
