import java.util.Scanner;

public class Pattern3 {
    static void main() {
        // PAttern3 Solide right angle triangle pattern
        /*
         *
         * *
         * * *
         * * * *
         * * * * *
         * */

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();

        for (int row=1; row<=n; row++) {
            for (int col=1; col<=row; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }

    }
}