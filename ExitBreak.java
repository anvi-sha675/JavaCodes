import java.util.Scanner;

public class ExitBreak {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        while(true){
            System.out.print("Enter a string (type 'exit' to quit): ");
            String str=input.next();
            if(str.equals("exit")){ //object comparison
                break;
            }
        }
        System.out.println("Exited the loop.");
        input.close();
    } 
}
