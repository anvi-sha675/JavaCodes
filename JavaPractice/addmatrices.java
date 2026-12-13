import java.util.*;
public class addmatrices {
    public static void main(String[] args) {
        int row, col;
        Scanner sc =new Scanner(System.in);
        System.err.println("enter rows");
        row=sc.nextInt();
        System.err.println("enter cols");
        col=sc.nextInt();
        int [][]arr1=new int[row][col];
        int [][]arr2=new int[row][col];
        int [][]sum=new int[row][col];
        for(int i=0;i<row;i++)
        {
            for(int j=0;j<col;j++)
            {
                arr1[i][j]=sc.nextInt();
            }
        }

        for(int i=0;i<row;i++)
        {
            for(int j=0;j<col;j++)
            {
                arr2[i][j]=sc.nextInt();
            }
        }
        for(int i=0;i<row;i++)
        {
            for(int j=0;j<col;j++)
            {
                sum[i][j]=arr1[i][j]+arr2[i][j];
            }
        }
        System.err.println("summ mat");
        for(int i=0;i<row;i++)
        {
            for(int j=0;j<col;j++)
            {
                System.err.println(sum[i][j]);
            }
        }
        sc.close();
    }
}
