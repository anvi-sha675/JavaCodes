import java.util.Scanner;

public class Perimeter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter side1: ");
        int a=input.nextInt();
        System.out.print("Enter side2: ");
        int b=input.nextInt();
        System.out.print("Enter side3: ");
        int c=input.nextInt();
        System.out.print("Enter side4: ");
        int d=input.nextInt();
        System.out.println("Perimeter is: "+(a+b+c+d));
        input.close();
    }
}
