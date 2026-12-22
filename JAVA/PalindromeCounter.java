import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class PalindromeCounter {

    private static boolean isPalindrome(String word) {
        word = word.toLowerCase();
        int start = 0, end = word.length() - 1;
        while (start < end) {
            if (word.charAt(start) != word.charAt(end)) return false;
            start++;
            end--;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println("NAME: ANVESHA");
        System.out.println("COURSE: B.TECH(CSE)");
        System.out.println("SEMESTER: 04");
        System.out.println("ROLL NUMBER: 14");
        System.out.println("UNIVERSITY ROLL NUMBER: 2394023");
        File file = new File("myfile.txt");
        int palindromeCount = 0;

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNext()) {
                String word = scanner.next();

                // Remove all non-alphabetic characters
                word = word.replaceAll("[^a-zA-Z]", "");
                if (!word.isEmpty() && isPalindrome(word)) {
                    palindromeCount++;
                }
            }
            System.out.println("Number of palindromes: " + palindromeCount);
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        }
    }
}
