class employee{
    int salary;
    String name;
    public int getsalary()
    {
        return salary;
    }
    public String getname()
    {
        return name;
    }
    public void setname(String n)
    {
        name = n;
    }
}public class class1 {
    public static void main(String[] args) {
        employee emp1=new employee();
        emp1.setname("anvesha");
        emp1.salary=100;
        System.out.println(emp1.getname());
        System.out.println(emp1.getsalary());

    }
}
