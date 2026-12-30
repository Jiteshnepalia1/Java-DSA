import java.util.Scanner;

public class Pattern17 {
    static void main() {
        // Pattern17 Alphabetic right-angled triangle
        /*

        E
        E D
        E D C
        E D C B
        E D C B A

        * */
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of rows: ");
        int n = sc.nextInt();

        for (int row=1; row<=n; row++) {
            for (int col=1; col<=row; col++) {
                System.out.print((char) ((n-col) + 'A') + " ");
            }
            System.out.println();
        }
    }
}
