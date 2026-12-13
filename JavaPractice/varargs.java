public class varargs {
    public static int sum(int...arr)
    {
        int sum=0;
        for(int num: arr)
        {
            sum+=num;
        }
        return sum/arr.length;
    }
    public static void main(String[] args) {
        System.out.println(sum(1,2,3,4,5));
        System.out.println(sum(3,4,5));
        System.out.println(sum(1,5));
        System.out.println(sum(1));
        System.out.println(sum());

    }
}
