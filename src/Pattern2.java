import java.util.Scanner;

public class Pattern2 {
    static void main() {
        // Pattern2 Solid rectangle pattern
        /*
         * * * * *
         * * * * *
         * * * * *
         * */
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of rows: ");
        int n = sc.nextInt();

        System.out.print("Enter the numbe of cols: ");
        int m = sc.nextInt();

        for (int row=1; row<=n; row++) {
            for (int col=1; col<=m; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}