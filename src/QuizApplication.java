
import java.util.Scanner;

public class QuizApplication {

    public static void main(String[] args) {

        // Create Scanner object to get user input
        Scanner sc = new Scanner(System.in);

        int score = 0;
        int answer;

        System.out.println("================================");
        System.out.println("       JAVA QUIZ APPLICATION");
        System.out.println("================================");

        // Question 1
        System.out.println("\n1. Which language is used for Android development?");
        System.out.println("1. HTML");
        System.out.println("2. Java");
        System.out.println("3. CSS");
        System.out.println("4. SQL");
        System.out.print("Enter your answer: ");

        answer = sc.nextInt();

        if (answer == 2) {
            System.out.println("Correct answer!");
            score++;
        } else {
            System.out.println("Wrong! Correct answer is Java.");
        }

        // Question 2
        System.out.println("\n2. Which keyword is used to create a class?");
        System.out.println("1. class");
        System.out.println("2. create");
        System.out.println("3. object");
        System.out.println("4. define");
        System.out.print("Enter your answer: ");

        answer = sc.nextInt();

        if (answer == 1) {
            System.out.println("Correct answer!");
            score++;
        } else {
            System.out.println("Wrong! Correct answer is class.");
        }

        // Question 3
        System.out.println("\n3. Which method is the starting point of Java?");
        System.out.println("1. start()");
        System.out.println("2. run()");
        System.out.println("3. main()");
        System.out.println("4. execute()");
        System.out.print("Enter your answer: ");

        answer = sc.nextInt();

        if (answer == 3) {
            System.out.println("Correct answer!");
            score++;
        } else {
            System.out.println("Wrong! Correct answer is main().");
        }

        // Question 4
        System.out.println("\n4. Which symbol ends a Java statement?");
        System.out.println("1. .");
        System.out.println("2. ,");
        System.out.println("3. :");
        System.out.println("4. ;");
        System.out.print("Enter your answer: ");

        answer = sc.nextInt();

        if (answer == 4) {
            System.out.println("Correct answer!");
            score++;
        } else {
            System.out.println("Wrong! Correct answer is ;");
        }

        // Question 5
        System.out.println("\n5. Which data type stores whole numbers?");
        System.out.println("1. int");
        System.out.println("2. float");
        System.out.println("3. char");
        System.out.println("4. boolean");
        System.out.print("Enter your answer: ");

        answer = sc.nextInt();

        if (answer == 1) {
            System.out.println("Correct answer!");
            score++;
        } else {
            System.out.println("Wrong! Correct answer is int.");
        }

        // Display final score
        System.out.println("\n================================");
        System.out.println("           QUIZ RESULT");
        System.out.println("================================");
        System.out.println("Your Score: " + score + " / 5");

        if (score >= 3) {
            System.out.println("Congratulations! You passed.");
        } else {
            System.out.println("Keep practicing!");
        }

        sc.close();
    }
}
