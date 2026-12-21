import java.util.Scanner;

public class IT26102734Lab7Q3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        for (int i = 1; i <= 5; i++) {
            System.out.print("Enter bill amount: ");
            double amount = input.nextDouble();

            System.out.print("Enter payment mode (C/O): ");
            char mode = input.next().charAt(0);

            if (mode == 'C' || mode == 'c') {
                double discount = amount * 5 / 100;
                double finalAmount = amount - discount;
                System.out.println("Final amount: " + finalAmount);
            } else if (mode == 'O' || mode == 'o') {
                System.out.println("Final amount: " + amount);
            } else {
                System.out.println("Payment Mode is Not Valid");
            }
        }
    }
}
