import java.util.Scanner;

public class Pattern8 {
    static void main() {
        // Pattern8 Hollow rectangle pattern
        /*
        * * * * * *
        *         *
        *         *
        * * * * * *
        * */
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of rows: ");
        int n = sc.nextInt();

        System.out.print("Enter the number of columns: ");
        int m = sc.nextInt();

        for (int row=1; row<=n; row++) {
            for (int col=1; col<=m; col++) {
                if (row==1 ||  row==n) {
                    System.out.print("* ");
                } else if (col==1 || col==m) {
                    System.out.print("* ");
                }
                else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
