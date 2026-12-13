import java.util.Scanner;

public class AreaTriangle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter value of base: ");
        int base=input.nextInt();
        System.out.print("Enter value of height: ");
        int height=input.nextInt();
        System.out.println("Area of triangle formed is: "+ (0.5*base*height));
        input.close();
    }
}
