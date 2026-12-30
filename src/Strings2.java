import java.util.Scanner;

public class Strings2 {

    static int stringLength(String str) {
        char[] ch = str.toCharArray();

        int i = 0;
        while (i<ch.length) i++;

        return i;
    }

    static void main(String[] args) {
        // count length of string without length()
        Scanner sc = new Scanner(System.in);

        // Taking string input;
        System.out.print("Enter the input string: ");
        String str = sc.nextLine();

        System.out.println("Length of input string '" + str + "': " +  stringLength(str));

        sc.close();
    }
}
