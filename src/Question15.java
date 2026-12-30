import java.util.Scanner;

public class Question15 {

    static boolean isEven(int number) {
        boolean num = (number % 2 == 0) ? true : false;
        return  num;
    }


    static void main(String[] args) {
        // create a method isEven(int number) that returns true if number is even.
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number: ");
        int number = sc.nextInt();

        boolean num = isEven(number);

        if (num) System.out.println(number +  " is even.");
        else System.out.println(number + " is odd.");
    }
}
