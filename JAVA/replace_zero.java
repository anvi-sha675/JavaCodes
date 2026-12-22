import java.util.Scanner;

public class replace_zero{
    public static void main(String[] args) {
        System.out.println("NAME: ANVESHA");
        System.out.println("COURSE: B.TECH(CSE)");
        System.out.println("SEMESTER: 04");
        System.out.println("ROLL NUMBER: 14");
        System.out.println("UNIVERSITY ROLL NUMBER: 2394023");
        Scanner scanner = new Scanner(System.in);

        // Input the integer from the user
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();

        int result = 0, position = 0;

        // If the input is 0, directly replace it with 1
        if (num == 0) {
            result = 1;
        }

        // Process each digit of the number
        while (num > 0) {
            int digit = num % 10; // Extract last digit
            if (digit == 0) {
                digit = 1; // Replace 0 with 1
            }
            // Reconstruct the number using Math.pow()
            result += digit * Math.pow(10, position);
            position++;
            num /= 10; // Remove the last digit
        }

        // Print the modified number
        System.out.println("New number: " + result);

        scanner.close();
    }
}
