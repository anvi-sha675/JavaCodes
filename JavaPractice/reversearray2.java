public class reversearray2 {
    public static void main(String[] args) {
        int []arr={10, 8,6,4,2,0,1,3,5,7,9};
        int l=arr.length;
        int m=Math.floorDiv(l, 2);
        for(int i=0;i<m;i++)
        {
            int temp=arr[i];
            arr[i]=arr[l-i-1];
            arr[l-i-1]=temp;
        }
        System.err.println("rev array");
        for(int i=0;i<l;i++)
        {
            System.err.println(arr[i]);
        }
    }

}
