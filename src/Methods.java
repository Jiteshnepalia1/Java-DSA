import java.util.Scanner;

public class Methods {

    // decleration/defination
    // this method prints table of 2
    static void print2table() {
        for (int i=1; i<=10; i++) {
            System.out.println("2 " + "X " + i + " = " + 2 * i);
        }
    }

    static void printSum(int x, int y) {
        System.out.println("SUM: " + (x + y));
    }

    static void printMultiplication(int a, int b) {
        int ans = a * b;
        System.out.println("Result: " + ans);
        return;
    }

    // Method overloading
    static int add(int p, int q) {
        return p + q;
    }

    static  int add(int p, int q, int r) {
        return p + q + r;
    }

    // call by value
    static void solve(int num) {
        System.out.println("Inside solve: " + num);
        num *= 10;
        System.out.println("Inside solve: " + num);
    }

    // scope of variable
    static  void printMultiples() {
        int value = 20;
        for (int i=1; i<=10; i++) {
            System.out.println(value * i);
        }
    }

    static void main() {
        /**
         * Methods:
                    It is an entity which is which enable us to reuse the block of code.
         * */
        Scanner sc = new Scanner(System.in);

        System.out.println("Printing table of 2:");
        // method call
        print2table();

        System.out.println("end");

        System.out.print("Enter the value of x: ");
        int x = sc.nextInt();
        System.out.print("Enter the value of y: ");
        int y = sc.nextInt();

        printSum(x, y);

        printMultiplication(5, 10);

        System.out.println(add(12, 13));

        // Method overloading
        int ans1 = add(1, 2);
        int ans2 = add(1, 2, 3);

        System.out.println("ans1: " + ans1);
        System.out.println("ans2: " + ans2);

        // call by value
        int num = 5;
        System.out.println("Inside main: " + num);
        solve(num);
        System.out.println("Inside main: " + num);

        // scope of variable
        //System.out.println(value);

    }
}
