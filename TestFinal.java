public class TestFinal {
    final int noOfWheels;
    final String model;
    final String engine;
    public TestFinal(int noOfWheels, String model, String engine){
        this.noOfWheels=noOfWheels;
        this.model=model;
        this.engine=engine;
    }
    public static void main(String[] args) {
        TestFinal car=new TestFinal(4, "BMW", "V8");
        System.out.println("Car Details: {No of Wheels: "+car.noOfWheels+", Model: "+car.model+", Engine: "+car.engine+"}");
    }
    
}
