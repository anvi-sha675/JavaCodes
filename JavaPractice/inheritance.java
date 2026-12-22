// import java.util.*;
class circle{
    public double radius;
    circle(double radius){
        System.out.println("i am circle param constr");
        this.radius=radius;
    }
    public double area(){
        return Math.PI*radius*radius;
    }
}
class cylinder extends circle{
    public double height;
    cylinder(double radius, double height){
        super(radius);
        System.out.println("i am cylinder param constr");
        this.height=height;
    }
    public double area(){
        return Math.PI*2*radius*radius*height;
    }
}
public class inheritance {
    public static void main(String[] args) {
        // circle obj1=new circle(12);
        cylinder obj=new cylinder(12, 3);
        System.out.println("area of cylinder is "+obj.area());
    }
}
