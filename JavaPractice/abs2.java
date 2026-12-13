interface animal{
    void eat();
    void sleep();
}
class monkey{
    void jump(){
        System.out.println("jumping");
    }
    void bite(){
        System.out.println("biting");
    }
}
class human extends monkey implements animal{
    void speak(){
        System.out.println("speaking");
    }
    public void eat(){
        System.out.println("eating");
    }
    public void sleep(){
        System.out.println("sleeping");
    }
}
public class abs2 {
    public static void main(String[] args) {
        // human h1=new human();
        // h1.speak();
        // h1.eat();
        // h1.sleep();
        // h1.jump();
        // h1.bite();
        animal a1=new human();
        a1.eat();
        a1.sleep();
        // a1.jump();
        monkey m1=new human();
        m1.jump();
        m1.bite();
        // m1.sleep();


    }

}
