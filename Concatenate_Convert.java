public class Concatenate_Convert {
    public static void main(String[] args) {
        String firstName="Prashant";
        String lastName="Joshi";
        String fullName=firstName+" "+lastName;
        String fullNameConcat=firstName.concat(" ").concat(lastName);
        System.out.println(fullName);;
        System.out.println(fullNameConcat);
        System.out.println(fullName.toUpperCase());

    }
}
