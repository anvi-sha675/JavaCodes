import java.util.Scanner;

public class CompoundInterest {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter principal amount: ");
        float p=sc.nextFloat();
        System.out.print("Enter rate of interest: ");
        float r=sc.nextFloat();
        System.out.print("Enter time in years: ");
        int t=sc.nextInt();
        double ci=p*(Math.pow((1+r/100), t));
        System.out.println("Compound Interest is: "+ci);
        sc.close();
    }
}
