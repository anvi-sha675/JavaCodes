public abstract class Shape {
    public Shape(){
        System.out.println("Inside constructor of shape");
    }
    public void draw(){
        System.out.println("Drawing a shape");
    }
    public abstract void printArea();
}
