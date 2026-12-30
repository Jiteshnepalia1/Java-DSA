import java.util.Scanner;

public class conditionals {
    static void main() {
        int dailyPractice = 12;

        if (dailyPractice >= 10) {
            System.out.println("Good consistency!");
        }

//        int age = 100;
//        if (age >= 18) {
//            System.out.println("You are eligible to vote");
//        }

        int score = 42;

        if (score >= 50) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }

//        int age = 20;
//        if (age > 18) {
//            System.out.println("Can vote");
//        }
//        else {
//            System.out.println("Cannot vote");
//        }

        int accuracy = 78;
        if (accuracy >= 90) {
            System.out.println("Excellent");
        } else if (accuracy >= 75) {
            System.out.println("Good");
        } else if (accuracy >= 60) {
            System.out.println("Average");
        }
        else {
            System.out.println("Needs Improvement");
        }

        int day = 3;

        if (day == 1) {
            System.out.println("Monday");
        } else if (day == 2) {
            System.out.println("Tuesday");
        } else if (day == 3) {
            System.out.println("Wednesday");
        } else if (day == 4) {
            System.out.println("Thursday");
        } else if (day == 5) {
            System.out.println("Friday");
        } else if (day == 6) {
            System.out.println("Saturday");
        }
        else {
            System.out.println("Sunday");
        }

        boolean hasSubscription = true;
        int solvedProblems = 220;

        if (hasSubscription) {

            if (solvedProblems >= 220) {
                System.out.println("Unlock Advanced Sheet");
            } else {
                System.out.println("practice More Problems");
            }

        } else {
            System.out.println("Upgrade to Premium");
        }

        int age = 12;
        char gender = 'M';

        if (gender == 'M') {
            System.out.println("You are a male");
            if (age > 18) {
                System.out.println("You are a male and age > 18");
            }
            else {
                System.out.println("You are male and age <= 18");
            }
        } else {
            System.out.println("You are not a male");
            if (age > 18) {
                System.out.println("You are not a male and age > 18");
            }
            else {
                System.out.println("You are not a male and age <= 18");
            }
        }

        int streakDays = 5;

        String status = (streakDays >= 30) ? "consistent" : "Irregular";

        System.out.println(status);

        age = 100;

        int ans = (age > 18) ? 22 : 12;

        System.out.println("Ans: " + ans);

        System.out.println("Enter the value for day");
        Scanner sc = new Scanner(System.in);
        day = sc.nextInt();

        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            default:
                System.out.println("Sunday");
        }





    }
}