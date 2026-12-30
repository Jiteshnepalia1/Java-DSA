import java.util.Scanner;

public class Question9 {
    static void main() {
        // print all the prime numbers from 1 to 100.

        System.out.println("Prime Numbers from 1 to 100:");

        for (int i=2; i<=100; i++) {
            boolean isprime = true;

            for (int j=2; j<i; j++) {
                if (i%j==0) {
                    isprime = false;
                    break;
                }
            }
            if (isprime) System.out.print(i + " ");
        }

    }
}