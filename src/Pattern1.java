public class Pattern1 {
    static void main() {
        // Pattern1 Solid square pattern
        /*
         * * * *
         * * * *
         * * * *
         * * * *
         * */

        int n = 8;

        for (int row=1; row<=n; row++) {
            // for each row -> n col
            for (int col=1; col<=n; col++) {
                System.out.print("* ");
            }
            // move to next line or row
            System.out.println();
        }
    }
}