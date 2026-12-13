import java.util.Scanner;

public class PasswordChecker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String pass;
        do{
            System.out.print("Enter password: ");
            pass=input.nextLine();
        }while(!isValidPassword(pass));
        System.out.println("Your password is valid");
        input.close();
    }
    public static boolean isValidPassword(String pass){
        return pass.length()>=6?true:false;
    }
}
