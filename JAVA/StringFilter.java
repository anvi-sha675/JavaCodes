import java.util.ArrayList;

public class StringFilter {

    public static void removeEvenLength(ArrayList<String> list) {
        // Iterate from the end to avoid ConcurrentModificationException
        for (int i = list.size() - 1; i >= 0; i--) {
            if (list.get(i).length() % 2 == 0) {
                list.remove(i);
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("NAME: ANVESHA");
        System.out.println("COURSE: B.TECH(CSE)");
        System.out.println("SEMESTER: 04");
        System.out.println("ROLL NUMBER: 14");
        System.out.println("UNIVERSITY ROLL NUMBER: 2394023");
        ArrayList<String> words = new ArrayList<String>();
        words.add("apple");
        words.add("banana");
        words.add("kiwi");
        words.add("pear");
        words.add("plum");

        System.out.println("Original list: " + words);
        removeEvenLength(words);
        System.out.println("After removing even-length strings: " + words);
    }
}
