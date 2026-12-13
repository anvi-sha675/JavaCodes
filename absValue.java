import java.util.Scanner;

public class absValue {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num=sc.nextInt();
        int res=num>0?num:-num;
        System.out.println("The absolute value is: "+res);
        sc.close();
    }
}
