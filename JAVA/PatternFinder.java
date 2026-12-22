import java.util.Scanner;

public class PatternFinder {
    public static void main(String[] args) {
        System.out.println("NAME: ANVESHA");
        System.out.println("COURSE: B.TECH(CSE)");
        System.out.println("SEMESTER: 04");
        System.out.println("ROLL NUMBER: 14");
        System.out.println("UNIVERSITY ROLL NUMBER: 2394023");
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a binary string (only 0s and 1s): ");
        String input = scanner.nextLine();

        int count = 0;
        int i = 0;
        int n = input.length();

        System.out.println("Matching patterns:");
        while (i < n - 2) {
            if (input.charAt(i) == '0') {
                int j = i + 1;
                boolean hasOne = false;

                // Track start of 1's
                int startOne = j;

                // Find contiguous 1s
                while (j < n && input.charAt(j) == '1') {
                    hasOne = true;
                    j++;
                }

                // If at least one 1 and ends with 0, it's a match
                if (hasOne && j < n && input.charAt(j) == '0') {
                    count++;
                    System.out.println(input.substring(i, j + 1)); // Print matched pattern
                    i = j; // Move past the matched pattern
                } else {
                    i++; // No match, move forward
                }
            } else {
                i++;
            }
        }

        System.out.println("Total 0(1+)0 patterns: " + count);
    }
}
