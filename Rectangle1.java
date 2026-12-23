public class Rectangle1 {
    private int area;
    public Rectangle1(int length, int breadth){
        this.area=length*breadth;
        System.out.println("Inside constructor of rectangle");
    }
    void draw(){
        System.out.println("Drawing a rectangle");
    }
    void printArea(){
        System.out.println("Area of rectangle is: "+this.area);
    }
    // public static void main(String[] args) {
    //     Rectangle1 rect=new Rectangle1(4,5);
    //     rect.draw();
    //     rect.printArea();
    // }
}
