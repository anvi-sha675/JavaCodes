import java.util.Scanner;

public class MaximumForEach {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int n=input.nextInt();
        int [] arr=new int[n];
        System.out.println("Enter the elements of the array: ");
        for(int i=0;i<n;i++){
            arr[i]=input.nextInt();
        }
        int maxi=arr[0];
        for(int num:arr){
            if(num>maxi){
                maxi=num;
            }
        }
        System.out.println("The maximum element in the array is: "+maxi);
        input.close();
    }
}
