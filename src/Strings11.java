import java.util.Scanner;

public class Strings11 {
    static int countWordsInAString(String str) {
        int counts = 0;
        String[] stringArr = str.split(" ");

        for (int i=0; i<stringArr.length; i++) {
            counts++;
        }

        return counts;
    }
    static void main(String[] args) {
        // counts words in a sentence
        Scanner sc = new Scanner(System.in);

        // taking input from the user
        String str = sc.nextLine();

        System.out.println("String -> " + str);

        System.out.println("Total words in a string '" + str + "': " + countWordsInAString(str));

        sc.close();
    }
}
