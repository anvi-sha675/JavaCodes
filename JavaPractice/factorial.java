import java.util.*;
public class factorial {
    public static void main(String[] args) {
        int n, fact=1;
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter any number");
        n=sc.nextInt();
        while(n>0)
        {
            fact*=n;
            n--;
        }
        System.out.println(fact);
        sc.close();
    }
}
