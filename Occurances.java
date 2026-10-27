import java.util.Scanner;

public class Occurances {
   public static void main(String[] args) {
    Scanner input=new Scanner(System.in);
    System.out.print("Enter the size of array: ");
    int n=input.nextInt();
    int [] arr=new int[n];
    System.out.println("Enter the elements of the array: ");
    for(int i=0;i<n;i++){
        arr[i]=input.nextInt();
    }
    System.out.print("Enter a number: ");
    int count=0;
    int num=input.nextInt();
    for(int i=0;i<n;i++){
        if(arr[i]==num){
            count++;
        }
    }
    System.out.println("The number "+num+" occurs "+count+" times in the array.");
    input.close();

   } 
}
