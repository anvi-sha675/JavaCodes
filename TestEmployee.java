class Employee {
    private String name;
    private int age;
    private int salary;
    Employee(String name, int age, int salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
    }
    public int getSalary() {
        return salary;
    }
    public void setSalary(int salary){
        if(salary<=0){
            System.out.println("Salary cannot be negative or zero");
        }else{
            this.salary=salary;
        }
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    String getEmployeeDetails(){
        return "Name: "+name+", Age: "+age+", Salary: "+salary;
    }
}
public class TestEmployee{
    public static void main(String[] args) {
        Employee emp=new Employee("John", 30, 50000);
        System.out.println(emp.getEmployeeDetails());
        emp.setName("Ram");
        System.out.println(emp.getEmployeeDetails());
        emp.setAge(40);
        System.out.println(emp.getEmployeeDetails());
        emp.setSalary(80000);
        System.out.println(emp.getEmployeeDetails());
    }
}
