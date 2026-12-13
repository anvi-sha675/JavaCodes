import java.util.ArrayList;

public class PairSwapper {

    public static void swapPairs(ArrayList<String> list) {
        for (int i = 0; i < list.size() - 1; i += 2) {
            // Swap element at i with i+1
            String temp = list.get(i);
            list.set(i, list.get(i + 1));
            list.set(i + 1, temp);
        }
    }

    public static void main(String[] args) {
        System.out.println("NAME: ANVESHA");
        System.out.println("COURSE: B.TECH(CSE)");
        System.out.println("SEMESTER: 04");
        System.out.println("ROLL NUMBER: 14");
        System.out.println("UNIVERSITY ROLL NUMBER: 2394023");
        ArrayList<String> list1 = new ArrayList<String>();
        list1.add("four");
        list1.add("score");
        list1.add("and");
        list1.add("seven");
        list1.add("years");
        list1.add("ago");

        System.out.println("Before swap (even): " + list1);
        swapPairs(list1);
        System.out.println("After swap: " + list1);

        ArrayList<String> list2 = new ArrayList<String>();
        list2.add("to");
        list2.add("be");
        list2.add("or");
        list2.add("not");
        list2.add("to");
        list2.add("be");
        list2.add("hamlet");

        System.out.println("\nBefore swap (odd): " + list2);
        swapPairs(list2);
        System.out.println("After swap: " + list2);
    }
}
