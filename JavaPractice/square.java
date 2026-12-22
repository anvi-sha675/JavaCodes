class square1{
    int side;
    public int area()
    {
        return side*side;
    }
    public int perim()
    {
        return 4*side;
    }
}public class square {
    public static void main(String[] args) {
        square1 c1=new square1();
        c1.side=3;
        System.out.println(c1.area());
        System.out.println(c1.perim());
    }
}
