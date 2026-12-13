public class Student_toString{
    String name;
    int age;
    int marks;
    String roll_no;
    String house;
    Student_toString(String name, int age, int marks, String roll_no, String house){
        this.name=name;
        this.age=age;
        this.marks=marks;
        this.roll_no=roll_no;
        this.house=house;
    }
    public String toString(){
        return "Student Details: {Name: "+name+", Age: "+age+", RollNumber: "+roll_no+", Marks: "+marks+", House: "+house+"}";
    }
    public static void main(String[] args) {
        Student_toString stu1= new Student_toString("Prashant", 30, 80, "001", "Red");
        System.out.println(stu1);
    }
}