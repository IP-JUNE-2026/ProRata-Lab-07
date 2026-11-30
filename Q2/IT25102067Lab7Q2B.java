public class IT25102067Lab7Q2B {
    public static void main(String[] args) {

        // Outer loop 
        for (int number = 1; number <= 5; number++) {

            // Print the number
            System.out.print(number + " - ");

           
		   // Inner loop
            for (int star = 1; star <= number; star++) {
                System.out.print("* ");
            }

            System.out.println();
        }
    }
}