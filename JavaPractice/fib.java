public class fib {
    public static int fibb(int n)
    {
        if(n==0|| n==1)
        {
            return 0;
        }
        else if(n==2){
            return 1;
        }
        else{
            return fibb(n-1)+fibb(n-2);
        }
    }
 public static void main(String[] args) {
    int n=7;
    int res=fibb(n);
    System.out.println("Fibonacci number at position "+n+" is "+res);
 }   
}
