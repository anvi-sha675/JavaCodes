import java.util.Scanner;

class MyCalculator {

    public int power(int n, int p) throws Exception {
        if (n == 0 && p == 0) {
            throw new Exception("n and p should not be zero.");
        } else if (n < 0 || p < 0) {
            throw new Exception("n or p should not be negative.");
        } else {
            return (int)Math.pow(n, p);
        }
    }

    public static void main(String[] args) {
        System.out.println("NAME: ANVESHA");
        System.out.println("COURSE: B.TECH(CSE)");
        System.out.println("SEMESTER: 04");
        System.out.println("ROLL NUMBER: 14");
        System.out.println("UNIVERSITY ROLL NUMBER: 2394023");
        Scanner sc = new Scanner(System.in);
        MyCalculator calculator = new MyCalculator();

        System.out.println("Enter pairs of n and p (enter non-integer to stop):");

        while (sc.hasNextInt()) {
            int n = sc.nextInt();
            if (!sc.hasNextInt()) break;
            int p = sc.nextInt();

            try {
                int result = calculator.power(n, p);
                System.out.println(result);
            } catch (Exception e) {
                System.out.println("java.lang.Exception: " + e.getMessage());
            }
        }

        sc.close();
    }
}
