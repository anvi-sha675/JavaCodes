public class WordsStringBuilder {
    public static void main(String[] args) {
        String[] arr=new String[]{"java programming","is a programming language","java is a platform"};
        StringBuilder sb=new StringBuilder();
        for(String str:arr){
            sb.append(str).append(" ");
        }
        System.out.println(sb);
    }
}
