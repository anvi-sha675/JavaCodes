public class Circle1 extends Shape{
    private int radius;
    private static final double PI=3.14;

    public Circle1(int radius){
        super();
        this.radius=radius;
        System.out.println("Inside constructor of circle");
    }
    public void draw(){
        System.out.println("Drawing a circle");
    }
    public void printArea(){
        System.out.println("Area of circle is: "+(PI*radius*radius));
    }

    void rectangleArea(double length, double breadth){
        System.out.println("Area of rectangle is: "+(length*breadth));
    }

    void squareArea(double side){
        System.out.println("Area of square is: "+(side*side));
    }

    void circleArea(double radius){
        System.out.println("Area of circle is: "+(PI*radius*radius));
    }
}
