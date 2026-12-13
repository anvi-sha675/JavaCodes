import java.util.Scanner;

public class SwapNumbers {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter first number: ");
        int num1=input.nextInt();
        System.out.print("Enter second number: ");
        int num2=input.nextInt();
        System.out.println("Numbers before swapping:");
        System.out.println("First number: "+num1+ " "+"Second number:"+num2);
        int temp=num1;
        num1=num2;
        num2=temp;
        System.out.println("Numbers after swapping:");
        System.out.println("First number: "+num1+ " "+ "Second number:"+num2);
        input.close();
    }
}
