import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter first number: ");
        int num1=input.nextInt();
        System.out.print("Enter second number: ");
        int num2=input.nextInt();
        System.out.print("Enter operation (+, -, *, /): ");
        String op=input.next();
        switch(op){
            case "+":
                System.out.println("Result: "+(num1+num2));
                break;
            case "-":
                System.out.println("Result: "+(num1-num2));
                break;
            case "*":
                System.out.println("Result: "+(num1*num2));
                break;
            case "/":
                System.out.println("Result: "+(num1/num2));
                break;
            default:
                System.out.println("Invalid operation");
                break;
        }
        input.close();
    }
}
