import java.util.Scanner;

public class amount{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("NAME: ANVESHA");
        System.out.println("COURSE: B.TECH(CSE)");
        System.out.println("SEMESTER: 04");
        System.out.println("ROLL NUMBER: 14");
        System.out.println("UNIVERSITY ROLL NUMBER: 2394023");
        int ch = 1;

        while (ch == 1) {
            System.out.println("MENU");
            System.out.println("1. Term Deposit");
            System.out.println("2. Recurring Deposit");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1: // Term Deposit
                    System.out.print("Enter Principal Amount (p): ");
                    double p = scanner.nextDouble();
                    System.out.print("Enter Rate of Interest (r): ");
                    double r = scanner.nextDouble();
                    System.out.print("Enter Time Period in Years (n): ");
                    int n = scanner.nextInt();

                    // Calculate maturity amount for Term Deposit
                    double a = p * Math.pow((1 + r / 100.0), n);
                    System.out.println("Maturity Amount for Term Deposit: " + a);
                    break;

                case 2: // Recurring Deposit
                    System.out.print("Enter Monthly Installment (p): ");
                    double pRD = scanner.nextDouble();
                    System.out.print("Enter Rate of Interest (r): ");
                    double rRD = scanner.nextDouble();
                    System.out.print("Enter Time Period in Months (n): ");
                    int nRD = scanner.nextInt();

                    // Calculate maturity amount for Recurring Deposit
                    double aRD = (pRD * nRD) + (pRD * nRD * (nRD + 1) / 2.0 * (rRD / 100) * (1.0 / 12));
                    System.out.println("Maturity Amount for Recurring Deposit: " + aRD);
                    break;

                case 3:
                    System.out.println("Exiting...");
                    scanner.close();  // Close scanner here before exiting
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
                    System.out.println("Enter a valid choice!!");
            }

            System.out.println("Do you want to perform more operations?");
            System.out.print("Enter 1 for Yes or 0 to Exit: ");
            ch = scanner.nextInt();
        }
        scanner.close();  // Close scanner after the loop ends
        // System.out.println("Thank you for using our service!");
    }
}


