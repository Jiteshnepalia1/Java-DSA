import java.util.Scanner;

public class Question5 {
    static void main() {
        /*
        Take input 5 subject's marks,
        drop the least one and calculate the overall percentage only
        the top 4 marks, print it.
        * */
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the 1st subject makrs: ");
        float s1 = sc.nextFloat();
        System.out.print("Enter the 2nd subject makrs: ");
        float s2 = sc.nextFloat();
        System.out.print("Enter the 3rd subject makrs: ");
        float s3 = sc.nextFloat();
        System.out.print("Enter the 4th subject makrs: ");
        float s4 = sc.nextFloat();
        System.out.print("Enter the 5th subject makrs: ");
        float s5 = sc.nextFloat();

        float total = s1 + s2 + s3 + s4 + s5;

        float least = s1;

        if (s2 < least) least = s2;
        else if (s3 < least) least = s3;
        else if (s4 < least) least = s4;
        else if (s5 < least) least = s5;

        float topFourTotal = total - least;

        float percentage = (topFourTotal / 400) * 100;

        System.out.println("Percentage: " + percentage + "%");
    }
}