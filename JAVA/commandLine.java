public class commandLine {
    public static void main(String[] args) {
        System.out.println("NAME: ANVESHA");
      System.out.println("COURSE: B.TECH(CSE)");
      System.out.println("SEMESTER: 04");
      System.out.println("ROLL NUMBER: 14");
      System.out.println("UNIVERSITY ROLL NUMBER: 2394023");
      System.err.println("\n");
      System.err.println("USING COMMAND LINE ARGUMENTS");

        int sem=Integer.parseInt(args[3]);
        int rno=Integer.parseInt(args[4]);
        System.out.println("Name: "+args[0]);
        System.out.println("Course: "+args[1]);
        System.out.println("University: "+args[2]);
        System.out.println("Semester: "+sem);
        System.out.println("Roll No: "+rno);
}
}
