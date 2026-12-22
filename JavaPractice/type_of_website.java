import java.util.Scanner;
public class type_of_website {
    public static void main(String[] args) {
        String str;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter website");
        str=sc.nextLine();
        if(str.endsWith(".com"))
        {
            System.out.println("commercial");
        }
        else if(str.endsWith(".org"))
        {
            System.out.println("organization");
        }
        else if(str.endsWith(".in"))
        {
            System.out.println("indian");
        }
        sc.close();
    }
}
