
import java.util.Scanner;

public class StudentApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Student student = new Student();

        System.out.println("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.println("Enter Course Name: ");
        String courseName = sc.nextLine();

        System.out.println("Enter Completed Topics:");
        int completedTopics = sc.nextInt();

        System.out.println("Enter Questions Solved:");
        int questionsSolved = sc.nextInt();

        student.name = name;
        student.courseName = courseName;
        student.completedTopics = completedTopics;
        student.questionsSolved = questionsSolved;

        int choice;

        do {

            System.out.println("==============================");
            System.out.println("   STUDENT PRACTICE TRACKER   ");
            System.out.println("==============================");
            System.out.println();
            System.out.println("1. View Student Details");
            System.out.println("2. View Progress");
            System.out.println("3. Add Completed Topics");
            System.out.println("4. Add Solved Questions");
            System.out.println("5. Exit");
            System.out.println();

            System.out.println("Enter your choice: ");
            choice = sc.nextInt();

            while (choice < 1 || choice > 5) {

                System.out.println("Invalid choice.");
                System.out.println("Please enter a value between 1 and 5.");

                System.out.println("Enter your choice: ");
                choice = sc.nextInt();
            }

            if (choice == 1) {
                student.displayDetails();
            } else if (choice == 2) {
                student.displayProgress();
            } else if (choice == 3) {
                System.out.println("How many new Topics did you complete?");
                int newTopicsCompleted = sc.nextInt();
                student.addTopics(newTopicsCompleted);
                System.out.println("Topics updated successfully.");
                System.out.println("Total Completed Topics: " + student.completedTopics);
            } else if (choice == 4) {
                System.out.println("How many Questions did you solve?");
                int newQuestionsSolved = sc.nextInt();
                student.addQuestions(newQuestionsSolved);
                System.out.println("Questions updated successfully.");
                System.out.println("Total Questions Solved: " + student.questionsSolved);
            }
        } while (choice != 5);

        System.out.println("Thank you for using Student Practice Tracker.");
        System.out.println("Keep Practicing!");

        sc.close();
    }
}
