import java.util.Scanner;

public class StudentScore{
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter student's score: ");
        int score=input.nextInt();
        String result=score>80?"High": score>50 && score<80?"Medium":"Low";
        System.out.println("The student's score is: "+result);
        input.close();
    }
}