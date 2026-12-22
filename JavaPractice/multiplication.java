import java.util.*;
public class multiplication {
    public static void main(String[] args) {
        int n;
        Scanner sc=new Scanner(System.in);
        n=sc.nextInt();
        // for(int i=1;i<=10;i++)
        // {
        //     System.out.println(n+" * "+ i +"="+ n*i);
        // }
        // sc.close();
        for(int i=10;i>0;i--)
        {
            System.out.println(n+"*"+ i+"="+ n*i);
        }
        sc.close();
    }
}
