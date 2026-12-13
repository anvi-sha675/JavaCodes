import java.util.*;
public class n_even {
    public static void main(String[] args) {
        int n=0, sum=0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of terms: ");
        n=sc.nextInt();
        for(int i=0;i<n;i++)
        {
            System.out.println(i*2);
            sum+=i*2;
        }
        System.out.println("Sum of even numbers is: "+sum);
        sc.close();
    }
}
