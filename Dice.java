public class Dice {
    int roll(){
        double random=Math.random()*6;
        return (int)Math.round(Math.ceil(random));
    }
    public static void main(String[] args) {
        Dice d1=new Dice();
        int i=0;
        while(i<10){
            System.out.println("Dice rolled: "+d1.roll());
            i++;
        }
    }
}
