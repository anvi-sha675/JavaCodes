import java.util.Scanner;
public class number {
    public static void main(String []args)
    {
        int num=10;
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(n>num);

        sc.close();
    }
}
