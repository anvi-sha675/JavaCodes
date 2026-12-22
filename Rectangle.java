public class Rectangle {
    int length;
    int breadth;
    public Rectangle(int length, int breadth){
        this.length=length;
        this.breadth=breadth;
        System.out.println("Inside constructor");
    }
    void draw(){
        System.out.println("Drawing a rectangle");
    }
    void printArea(){
        System.out.println("Area of rectangle is: "+(length*breadth));
    }
    public static void main(String[] args) {
        Rectangle rect=new Rectangle(4,5);
        rect.draw();
        rect.printArea();
        rect.length=5;
        rect.breadth=10;
        rect.printArea();
    }
}
