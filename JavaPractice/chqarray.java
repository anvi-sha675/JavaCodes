import java.util.Scanner;
public class chqarray {
    public static void main(String[] args) {
        int target, n;
        Scanner sc=new Scanner(System.in);
        n=sc.nextInt();
        int []arr=new int[n];
        System.err.println("enter target value");
        target=sc.nextInt();
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        for(int element: arr)
        {
            if(element==target)
            {
                System.err.println("element found");
                break;
            }
        }
        sc.close();
    }
}
