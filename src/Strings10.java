import java.util.Scanner;

public class Strings10 {

    static boolean onlyDigits(String str) {
        if (str.isEmpty()) {
            return false;
        }
        else {
            for (int i=0; i<str.length(); i++) {
                if (str.charAt(i) < '0' || str.charAt(i) > '9') {
                    return false;
                }
            }
        }

        return true;
    }


    static void main(String[] args) {
        // check if string contain only digits
        Scanner sc = new Scanner(System.in);

        // taking input from user
        System.out.print("Enter the input string: ");
        String str = sc.nextLine();

        System.out.println("Given String -> " + str);

        if (onlyDigits(str)) {
            System.out.println("Yes given string " + str + " consist only digit");
        }
        else {
            System.out.println("Yes given string " + str + " consist not only digit");
        }

        sc.close();
    }
}
