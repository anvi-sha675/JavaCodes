import java.util.Scanner;

public class SimpleInterest {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter principal amount: ");
        float p=input.nextFloat();
        System.out.print("Enter rate of interest: ");
        float r=input.nextFloat();
        System.out.print("Enter time in years: ");
        int t=input.nextInt();
        System.out.println("Simple Interest is: "+((p*r*t)/100));
        input.close();
    }
}
