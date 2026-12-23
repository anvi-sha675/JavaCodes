public class Main {
    public static void main(String[] args) {
        // new Shape(); abstract class cannot be instantiated
        Rectangle1 rectt=new Rectangle1(5,5);
        rectt.draw();
        rectt.printArea();
        Circle1 circle=new Circle1(8);
        circle.draw();
        circle.printArea();
    }
}
