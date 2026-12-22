public class reversearray {
    public static void main(String[] args) {
        // int[] marks={10, 20, 30, 40, 50};
        float sum=0;
        // for(int i=marks.length-1;i>=0;i--)
        // {
        //     System.out.println(marks[i]);
        // }
        float[] mark={10.5f, 20.0f, 30.5f, 40.0f, 50.5f};
        for(int i=0;i<mark.length;i++)
        {
            sum+=mark[i];
        }
        System.out.println("Sum of array elements: "+sum);
    }
}
