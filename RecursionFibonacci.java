import java.util.Scanner;

public class RecursionFibonacci {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number of elements to be printed: ");
        int num=input.nextInt();
        for(int i=0;i<num;i++){
            System.out.print(fibonacci(i)+" ");
        }
        input.close();
    }
    public static int fibonacci(int num){
        if(num==0) return 0;
        if(num==1) return 1;
        return fibonacci(num-1)+fibonacci(num-2);
    }

}
