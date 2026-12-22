public class string {
    public static void main(String[] args) {
        String str=new String("Harry Code with Harry");
        String str1=str.toLowerCase();
        
        System.out.println(str1);
        String str2=str.replace(' ', '_');
        System.out.println(str2);

        String namee="Dear name, thanks a lot";
        namee=namee.replace("name", "anvesha");
        System.err.println(namee);

        String strr="this string  contains double and    triple  spaces";
        System.err.println(strr.indexOf("  "));
        System.err.println(strr.indexOf("   "));

    }
}
