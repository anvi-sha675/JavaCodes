import java.util.*;

public class ArrayDemo {

    // Method 1: Find all pairs in an array whose sum is equal to a given number
    void arrayFunc(int[] arr, int target) {
        System.out.println("Pairs of elements whose sum is " + target + " are:");
        boolean found = false;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    System.out.println(arr[i] + " + " + arr[j] + " = " + target);
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.println("No pairs found.");
        }
    }

    // Method 2: Merge two sorted arrays maintaining sorted order
    void arrayFunc(int[] A, int p, int[] B, int q) {
        int[] merged = new int[p + q];
        System.arraycopy(A, 0, merged, 0, p);
        System.arraycopy(B, 0, merged, p, q);

        Arrays.sort(merged);

        // Fill A with first p smallest elements
        for (int i = 0; i < p; i++) {
            A[i] = merged[i];
        }

        // Fill B with remaining elements
        for (int i = 0; i < q; i++) {
            B[i] = merged[p + i];
        }

        // Print the result
        System.out.println("Sorted Arrays:");
        System.out.println("A: " + Arrays.toString(A));
        System.out.println("B: " + Arrays.toString(B));
    }

    public static void main(String[] args) {
        System.out.println("NAME: ANVESHA");
        System.out.println("COURSE: B.TECH(CSE)");
        System.out.println("SEMESTER: 04");
        System.out.println("ROLL NUMBER: 14");
        System.out.println("UNIVERSITY ROLL NUMBER: 2394023");
        Scanner sc = new Scanner(System.in);
        ArrayDemo demo = new ArrayDemo();

        // === First method ===
        System.out.print("Enter size of array: ");
        int n = sc.nextInt();
        int[] arr1 = new int[n];

        System.out.println("Enter elements of the array:");
        for (int i = 0; i < n; i++) {
            arr1[i] = sc.nextInt();
        }

        System.out.print("Enter target sum: ");
        int target = sc.nextInt();

        demo.arrayFunc(arr1, target);

        // === Second method ===
        System.out.print("\nEnter size of first sorted array A: ");
        int p = sc.nextInt();
        int[] A = new int[p];
        System.out.println("Enter elements of array A (sorted):");
        for (int i = 0; i < p; i++) {
            A[i] = sc.nextInt();
        }

        System.out.print("Enter size of second sorted array B: ");
        int q = sc.nextInt();
        int[] B = new int[q];
        System.out.println("Enter elements of array B (sorted):");
        for (int i = 0; i < q; i++) {
            B[i] = sc.nextInt();
        }

        demo.arrayFunc(A, p, B, q);
        
        sc.close();
    }
}
