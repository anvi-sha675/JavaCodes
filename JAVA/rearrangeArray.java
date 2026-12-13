import java.util.Scanner;

public class rearrangeArray{
    public static void main(String[] args) {
        System.out.println("NAME: ANVESHA");
        System.out.println("COURSE: B.TECH(CSE)");
        System.out.println("SEMESTER: 04");
        System.out.println("ROLL NUMBER: 14");
        System.out.println("UNIVERSITY ROLL NUMBER: 2394023");
        Scanner scanner = new Scanner(System.in);

        // Get the size of the array
        System.out.print("Enter the number of elements: ");
        int n = scanner.nextInt();
        
        // Declare the array
        int[] arr = new int[n];

        // Get array elements from user
        System.out.println("Enter the elements of the array: ");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        // Close the scanner to avoid resource leak
        scanner.close();

        // Display original array
        System.out.print("Original array: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        // Rearranging logic (Two-pointer approach)
        int left = 0, right = 0; // Two pointers

        while (right < arr.length) {
            // If the current element is negative, swap it to the left side
            if (arr[right] < 0) {
                if (left != right) {
                    // Swap arr[left] and arr[right]
                    int temp = arr[left];
                    arr[left] = arr[right];
                    arr[right] = temp;
                }
                left++; // Move the left pointer forward
            }
            right++; // Move the right pointer forward
        }

        // Display rearranged array
        System.out.print("Rearranged array: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}
