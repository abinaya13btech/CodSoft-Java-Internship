import java.util.Scanner;

public class GradeCalculator {

    // Get valid marks from user
    public static int getMarks(Scanner sc, String subject) {

        while (true) {

            System.out.print("Enter " + subject + " marks: ");
            String input = sc.nextLine();

            try {
                int marks = Integer.parseInt(input);

                if (marks >= 0 && marks <= 100) {
                    return marks;
                }
                else {
                    System.out.println(
                        "Invalid marks! Enter between 0 and 100."
                    );
                }

            } catch (NumberFormatException e) {
                System.out.println(
                    "Invalid input! Please enter numbers only."
                );
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] subjects = {
            "Java", "Python", "DBMS", "Computer Networks",
            "Operating Systems"
        };

        int total = 0;
        boolean pass = true;

        System.out.println("================================");
        System.out.println("    STUDENT GRADE CALCULATOR");
        System.out.println("================================");

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        // Get marks from user
        for (int i = 0; i < subjects.length; i++) {

            int marks = getMarks(sc, subjects[i]);

            total = total + marks;

            if (marks < 35) {
                pass = false;
            }
        }

        // Calculate average
        double average = total / 5.0;

        // Calculate grade
        String grade;

        if (!pass) {
            grade = "F";
        }
        else if (average >= 90) {
            grade = "A";
        }
        else if (average >= 80) {
            grade = "B";
        }
        else if (average >= 70) {
            grade = "C";
        }
        else if (average >= 60) {
            grade = "D";
        }
        else if (average >= 50) {
            grade = "E";
        }
        else {
            grade = "F";
        }

        // Display result
        System.out.println("\n================================");
        System.out.println("         STUDENT RESULT");
        System.out.println("================================");

        System.out.println("Student Name: " + name);

        System.out.println("Subject Marks:");

        for (int i = 0; i < subjects.length; i++) {
            System.out.println(subjects[i]);
        }

        System.out.println("Total Marks: " + total + "/500");

        System.out.printf(
            "Average Percentage: %.2f%%\n", average
        );

        System.out.println("Grade: " + grade);

        if (pass) {
            System.out.println("Result: PASS");
        }
        else {
            System.out.println("Result: FAIL");
        }

        System.out.println("================================");

        sc.close();
    }
}