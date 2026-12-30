import java.util.Scanner;

public class Question2 {
    static void main() {
        // Take input 5 subjects marks and print the overall percentage of student.
        Scanner sc = new Scanner(System.in);

        int fullMarks = 500;

        System.out.print("Enter 1st Subject marks: ");
        float subject1 = sc.nextFloat();
        System.out.print("Enter 2nd Subject marks: ");
        float subject2 = sc.nextFloat();
        System.out.print("Enter 3rd Subject marks: ");
        float subject3 = sc.nextFloat();
        System.out.print("Enter 4th Subject marks: ");
        float subject4 = sc.nextFloat();
        System.out.print("Enter 5th Subject marks: ");
        float subject5 = sc.nextFloat();

        float total = subject1 + subject2 + subject3 + subject4 + subject5;

        float percentage = (total / fullMarks) * 100;
        System.out.println("Percantage of student is: " + percentage);

    }
}