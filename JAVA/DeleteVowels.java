import java.util.Scanner;

public class DeleteVowels {
    public static void main(String[] args) {
        System.out.println("NAME: ANVESHA");
        System.out.println("COURSE: B.TECH(CSE)");
        System.out.println("SEMESTER: 04");
        System.out.println("ROLL NUMBER: 14");
        System.out.println("UNIVERSITY ROLL NUMBER: 2394023");
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        StringBuffer result = new StringBuffer(input);

        // Loop from end to start to avoid index shifting
        for (int i = result.length() - 1; i >= 0; i--) {
            char ch = Character.toLowerCase(result.charAt(i));
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                result.deleteCharAt(i);
            }
        }

        System.out.println("String after deleting vowels: " + result.toString());
    }
}
