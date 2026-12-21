import java.util.Scanner;

public class IT26102734Lab7Q1A {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int total = 0;

        for (int i = 1; i <= 4; i++) {
            System.out.print("Enter mark " + i + ": ");
            int mark = input.nextInt();
            total = total + mark;
        }

        double average = total / 4.0;
        System.out.println("Average: " + average);

        if (average >= 75 && average <= 100) {
            System.out.println("Distinction");
        } else if (average >= 50 && average < 75) {
            System.out.println("Credit");
        } else if (average >= 0 && average < 50) {
            System.out.println("Fail");
        } else {
            System.out.println("Invalid average");
        }
    }
}
