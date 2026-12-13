import java.util.Scanner;

public class friendly{
    public static void main(String[] args) {
        System.out.println("NAME: ANVESHA");
        System.out.println("COURSE: B.TECH(CSE)");
        System.out.println("SEMESTER: 04");
        System.out.println("ROLL NUMBER: 14");
        System.out.println("UNIVERSITY ROLL NUMBER: 2394023");
        Scanner scanner = new Scanner(System.in);

        // Input two numbers
        System.out.print("Enter first number: ");
        int num1 = scanner.nextInt();
        System.out.print("Enter second number: ");
        int num2 = scanner.nextInt();

        // Calculate sum of divisors
        int sum1=0, sum2=0;
        for (int i = 1; i <= num1 / 2; i++) { // Check divisors up to num/2
            if (num1 % i == 0) {
                sum1 += i;
            }
        }
        for (int i = 1; i <= num2 / 2; i++) { // Check divisors up to num/2
            if (num2 % i == 0) {
                sum2 += i;
            }
        }

        // Check if they are friendly pairs
        if (sum1==num1 && sum2 ==num2) {
            System.out.println("Friendly Pair");
        } else {
            System.out.println("Not Friendly Pair");
        }

        scanner.close();
    }
}
