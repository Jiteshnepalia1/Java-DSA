import java.util.Scanner;

public class Question19 {


    static void updateValue(int x) {
        System.out.println("Inside updateValue: " + x);
        x *= 10;
        System.out.println("Inside updateValue: " + x);
    }

    static void main(String[] args) {
        /*
        write a method updateVAlue(int x) and verify that original variable in
        main() does not change.
        * */
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number: ");
        int x = sc.nextInt();

        System.out.println("Inside main: " + x);
        updateValue(x);
        System.out.println("Inside main: " + x);
    }
}
