import java.util.Scanner;

public class equationMotion{
    public static void main(String[] args) {
        //s=ut+1/2at2
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the initial velocity (u): ");
        double u=sc.nextDouble();
        System.out.print("Enter the acceleration (a): ");
        double a=sc.nextDouble();
        System.out.print("Enter the time (t): ");
        double t=sc.nextDouble();
        double s=(u*t)+0.5*(a*Math.pow(t,2));
        System.out.println("The distance travelled (s) is: "+s);
        sc.close();
    }
    
}