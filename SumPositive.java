import java.util.Scanner;

public class SumPositive {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int n=input.nextInt();
        int [] arr=new int[n];
        System.out.println("Enter the elements of the array:");
        for(int i=0;i<n;i++){
            arr[i]=input.nextInt();
        }
        int sum=0;
        for(int num:arr){
            if(num<0) continue;
            sum+=num;
        }
        System.out.println("The sum of positive elements in the array is: "+sum);
        input.close();
    }
}
