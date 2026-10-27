import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {
        int num=7;
        Scanner input=new Scanner(System.in);
        int guess;
        do{
            System.out.print("Guess the number between 1 and 10: ");
            guess=input.nextInt();
        }while(num!=guess);
        System.out.println("Congratulations! You guessed the number.");
        input.close();
    }
}
