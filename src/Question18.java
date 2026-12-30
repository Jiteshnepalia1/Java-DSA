import java.util.Scanner;

public class Question18 {

    // Method with int parameter
    static void Display(int number) {
        System.out.println("Number: " + number);
    }

    // Overloaded method with String parameter
    static void Display(String message) {
        System.out.println("Message: " + message);
    }


    static void main(String[] args) {
        /*
        create an overloaded method Display() with one int parameter or
        one string parameter.
        **/
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number: ");
        int number = sc.nextInt();

        System.out.print("Enter the string message: ");
        String message = sc.next();

        Display(number);
        Display(message);
    }
}
