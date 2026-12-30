import java.util.Scanner;

public class Question16 {

    static int getMaximum(int A, int B) {
        int maxNum = (A > B)? A : B;
        return maxNum;
    }

    static void main(String[] args) {
        // create a method getMaximum(int A, int B) that returns the larger number.
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the 1st number: ");
        int a = sc.nextInt();

        System.out.print("Enter 2nd number: ");
        int b = sc.nextInt();

        System.out.println("Maximum number is: " + getMaximum(a, b));

    }
}
