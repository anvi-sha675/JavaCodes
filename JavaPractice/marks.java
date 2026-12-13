import java.util.Scanner;
public class marks {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter the actual marks in each subject");
        int totalsum=sc.nextInt();
        totalsum*=5;
        System.out.println("enter marks of 5 subjects:");
        int sub1=sc.nextInt();
        int sub2=sc.nextInt();
        int sub3=sc.nextInt();
        int sub4=sc.nextInt();
        int sub5=sc.nextInt();
        int sum=sub1+sub2+sub3+sub4+sub5;
        System.out.println(sum);
        int percent=(sum/totalsum)*100;
        System.out.println(percent);
        sc.close();
    }
}
