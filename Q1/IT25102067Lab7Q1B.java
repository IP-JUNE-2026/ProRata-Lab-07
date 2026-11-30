import java.util.Scanner;

public class IT25102067Lab7Q1B {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Repeat for 3 students
        for (int student = 1; student <= 3; student++) {

            System.out.println("Student " + student);

            // Enter four marks in one line
            System.out.print("Enter marks: ");

            double mark1 = input.nextDouble();
            double mark2 = input.nextDouble();
            double mark3 = input.nextDouble();
            double mark4 = input.nextDouble();

            // Calculate average
            double average = (mark1 + mark2 + mark3 + mark4) / 4;

            String grade;

            if (average >= 75) {
                grade = "Distinction";
            }
            else if (average >= 50) {
                grade = "Credit";
            }
            else {
                grade = "Fail";
            }

            // Display the results
            System.out.println("Average is : " + average);
            System.out.println("Overall Grade is : " + grade);
            System.out.println();
        }
    }
}