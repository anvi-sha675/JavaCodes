import java.util.Scanner;
public class day_of_week {
    public static void main(String [] args)
    {
        byte day_num;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the day number");
        day_num=sc.nextByte();
        switch(day_num)
        {
            // case 1:
            // System.out.println("Monday");
            // break;
            // case 2:
            // System.out.println("Tuesday");
            // break;
            // case 3:
            // System.out.println("wednesday");
            // break;
            // case 4:
            // System.out.println("Thursday");
            // break;
            // case 5:
            // System.out.println("Friday");
            // break;
            // case 6:
            // System.out.println("saturday");
            // break;
            // case 7:
            // System.out.println("sunday");
            // break;
            // default:
            // System.out.println("Invalid day number");

            case 1 -> System.out.println("monday");
            case 2 -> System.out.println("tuesday");
            case 3 -> System.out.println("wednesday");
            case 4 -> System.out.println("thursday");
            case 5 -> System.out.println("friday");
            case 6 -> System.out.println("saturday");
            case 7 -> System.out.println("sunday");
            default -> System.out.println("Invalid day number");
        }
        sc.close();
    }
}
