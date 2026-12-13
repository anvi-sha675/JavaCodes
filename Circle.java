import java.util.Scanner;

public class Circle {
    double radius;
    Circle(double radius){
        this.radius=radius;
    }
    double getArea(){
        return Math.PI*radius*radius;
    }
    double getCircumference(){
        return 2*Math.PI*radius;
    }
    public String toString(){
        return "Circle Details: Radius:"+radius+ ", Circumference: "+getCircumference()+ ", Area: "+getArea();
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the radius of the circle: ");
        double radius=sc.nextFloat();
        Circle c1=new Circle(radius);
        System.out.println(c1);
        sc.close();
    }
}
