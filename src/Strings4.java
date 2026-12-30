import java.util.Scanner;

public class Strings4 {

    /**
     * This function takes string str as input and prints the reverse of string.
     * <br>
     * <br>
     * Does not return anything.
     */
    static void stringReverse(String str) {
        for (int i=(str.length())-1; i>=0; i--) {
            System.out.print(str.charAt(i));
        }
    }

    static void main(String[] args) {
        // Reverse a string
        Scanner sc = new Scanner(System.in);

        // Taking input from user
        System.out.print("Enter the input string: ");
        String str = sc.nextLine();

        System.out.println("Given String -> " + str);
        System.out.print("Reverse String -> "); stringReverse(str);

        sc.close();
    }
}
