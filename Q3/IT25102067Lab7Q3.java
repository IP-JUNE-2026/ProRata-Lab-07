import java.util.Scanner;

public class IT25102067Lab7Q3 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Repeat the process for 5 customers
        for (int customer = 1; customer <= 5; customer++) {

            System.out.println("Customer " + customer);

            // Enter the total bill amount
            System.out.print("Enter total bill amount: ");
            double billAmount = input.nextDouble();

            // Enter the payment mode
            System.out.print("Enter mode of payment (C for cash, O for other): ");
            char paymentMode = input.next().charAt(0);

            // Check whether the payment mode is valid
            if (paymentMode == 'C' || paymentMode == 'c') {

                // Calculate the discount
                double discount = billAmount * 5 / 100;

                // Calculate the final amount
                double amountToPay = billAmount - discount;

                // Display the results
                System.out.println("Discount is: " + discount);
                System.out.println("Amount to be paid: " + amountToPay);
            }
            else if (paymentMode == 'O' || paymentMode == 'o') {
                System.out.println("No discount applicable");
                System.out.println("Amount to be paid: " + billAmount);
            }
            else {

                // Invalid payment mode
                System.out.println("Payment Mode is Not Valid");
            }

            System.out.println();
        }
    }
}