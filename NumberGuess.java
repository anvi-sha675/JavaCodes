import java.util.Scanner;

public class NumberGuess {
    int randomNumber;
    NumberGuess(){
        randomNumber=(int)Math.ceil(Math.random()*100);
    }
    int guess(int num){
        return num-randomNumber;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        NumberGuess n1=new NumberGuess();
        int num, res;
        do{
            System.out.print("Guess a number between 1 to 100: ");
            num=sc.nextInt();
            res=n1.guess(num);
            if(res==0){
                System.out.println("You guessed it right!");
            }else if(res<0){
                System.out.println("Your guess is low, try again");
            }else{
                System.out.println("Your guess is high, try again");
            }
        }while(res!=0);
        sc.close();
    }
}
