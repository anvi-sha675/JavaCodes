import java.util.ArrayList;

public class Arraylst{
    public static ArrayList<Integer> alternate(ArrayList<Integer> list1, ArrayList<Integer> list2) {
        ArrayList<Integer> result = new ArrayList<>();
        int size1 = list1.size();
        int size2 = list2.size();
        int minSize = size1 < size2 ? size1 : size2;

        for (int i = 0; i < minSize; i++) {
            result.add(list1.get(i));
            result.add(list2.get(i));
        }

        if (size1 > size2) {
            for (int i = minSize; i < size1; i++) {
                result.add(list1.get(i));
            }
        } else {
            for (int i = minSize; i < size2; i++) {
                result.add(list2.get(i));
            }
        }

        return result;
    }

    public static void main(String[] args) {
        System.out.println("NAME: ANVESHA");
        System.out.println("COURSE: B.TECH(CSE)");
        System.out.println("SEMESTER: 04");
        System.out.println("ROLL NUMBER: 14");
        System.out.println("UNIVERSITY ROLL NUMBER: 2394023");
        ArrayList<Integer> list1 = new ArrayList<>();
        list1.add(1);
        list1.add(2);
        list1.add(3);
        list1.add(4);
        list1.add(5);
        System.out.println(list1);

        ArrayList<Integer> list2 = new ArrayList<>();
        list2.add(6);
        list2.add(7);
        list2.add(8);
        list2.add(9);
        list2.add(10);
        list2.add(11);
        list2.add(12);
        System.out.println(list2);

        System.out.println(alternate(list1, list2));
    }
}
