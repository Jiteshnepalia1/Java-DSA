import java.util.Scanner;

public class Pattern9 {
    static void main() {
        // Pattern9 Hollow Right-angle triangle
        /*
            *
            * *
            *   *
            *     *
            * * * * *
        * */
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of rows: ");
        int n = sc.nextInt();

        for (int row=1; row<=n; row++) {
            for (int col=1; col<=row; col++) {
                if (row==1 || row==2 || row==n) {
                    System.out.print("* ");
                }
                else {
                    if (col==1 || col==row) {
                        System.out.print("* ");
                    }
                    else {
                        System.out.print("  ");
                    }
                }
            }
            System.out.println();
        }


    }
}
