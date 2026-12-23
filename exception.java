import java.util.Scanner;

public class exception {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a =sc.nextInt();
        int b =sc.nextInt();
        try{
            System.out.println("Division is: "+(a/b));
        } catch(Exception e){
            System.out.println("Divison by zero is not possible");
        } finally{
            System.out.println("Finally block is executed");
        }
        sc.close();
    }
}
