class employee{
    private int id;
    private String name;
    public void setDetails(int i, String s)
    {
        id = i;
        name = s;
    }
    public int getId(){
        return id;
    }
    public String getName()
    {
        return name;
    }
}
public class accessmodifiers {
    public static void main(String[] args) {
        employee e1=new employee();
        e1.setDetails(100, "anvi");
        System.out.println(e1.getId());
        System.out.println(e1.getName());
    }
}
