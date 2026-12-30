import java.util.Scanner;

public class Question17 {

    static float calculatePercentage(float obtained, float total) {
        float percentage = (obtained / total) * 100;
        return percentage;
    }

    static void main(String[] args) {
        // create a method calculatePercentage(int obtained, int total).
        Scanner sc = new Scanner(System.in);

        float totalMarks = 500;

        System.out.print("Enter 1st subject number: ");
        float sub1 = sc.nextInt();

        System.out.print("Enter 2nd subject number: ");
        float sub2 = sc.nextInt();

        System.out.print("Enter 3rd subject number: ");
        float sub3 = sc.nextInt();

        System.out.print("Enter 4th subject number: ");
        float sub4 = sc.nextInt();

        System.out.print("Enter 5th subject number: ");
        float sub5 = sc.nextInt();

        float obtained = sub1 + sub2 + sub3 + sub4 + sub5;

        float percentage = calculatePercentage(obtained, totalMarks);

        System.out.println("Overall percentage is: " + percentage);
    }
}
