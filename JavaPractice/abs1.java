abstract class pen{
    public abstract void write();
    public abstract void refill();
}
class fountainpen extends pen{
    public void write(){
        System.out.println("Pen is writing");
    }
    public void refill(){
        System.out.println("Pen is refilling");
    }
    public void chnagenib(){
        System.out.println("Pen nib is changed");
    }
}
public class abs1{
    public static void main(String[] args) {
        // fountainpen p1 = new fountainpen();
        // p1.chnagenib();
        // p1.write();
        // p1.refill();
        pen p1 = new fountainpen();
        // p1.chnagenib();
        p1.write();
        p1.refill();
    }
}
