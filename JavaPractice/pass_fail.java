import java.util.Scanner;
public class pass_fail {
    public static void main(String []args)
    {
        Scanner sc = new Scanner(System.in);
        byte m1, m2, m3;
        System.out.println("Enter your marks in Physics:");
        m1=sc.nextByte();
        System.out.println("Enter your marks in Chemistry:");
        m2=sc.nextByte();
        System.out.println("Enter your marks in Mathematics:");
        m3=sc.nextByte();
        float avg=(m1+m2+m3)/3.0f;
        System.out.println("your percentage is:" + avg);
        if(avg>=40 && m1>=33 && m2>=33 && m3>=33)
        {
            System.out.println("You are pass");
        }
        else{
            System.out.println("You are fail");
        }
        sc.close();
    }
}
