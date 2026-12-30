public class Question12 {
    static void main() {
        /*
        print all the integers in the range from 50 to 100,
        that are perfectly divisible by 7.
        * */

        System.out.println("print integers in the range from 50 to 100 perfectly divisible by 7.");

        for (int i=50; i<=100; i++) {
            if (i%7==0) System.out.print(i + " ");
        }

    }
}