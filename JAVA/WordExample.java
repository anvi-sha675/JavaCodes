public class WordExample {
    private String strdata;

    // Parameterized constructor
    public WordExample(String strdata) {
        if (!strdata.endsWith(".") && !strdata.endsWith("?") && !strdata.endsWith("!")) {
            throw new IllegalArgumentException("Sentence must end with '.', '?' or '!'");
        }
        this.strdata = strdata.trim();
    }

    // Method to check if a character is a vowel
    private boolean isVowel(char ch) {
        return "AEIOU".indexOf(ch) != -1;
    }

    // Method to count words beginning and ending with a vowel
    public void countWord() {
        String[] words = strdata.substring(0, strdata.length() - 1).trim().split("\\s+");
        int count = 0;
        for (String word : words) {
            int len = word.length();
            if (len > 0 && isVowel(word.charAt(0)) && isVowel(word.charAt(len - 1))) {
                count++;
            }
        }
        System.out.println("Number of words beginning and ending with a vowel: " + count);
    }

    // Method to rearrange and print the sentence
    public void placeWord() {
        String[] words = strdata.substring(0, strdata.length() - 1).trim().split("\\s+");
        StringBuilder vowelsStartEnd = new StringBuilder();
        StringBuilder others = new StringBuilder();

        for (String word : words) {
            int len = word.length();
            if (len > 0 && isVowel(word.charAt(0)) && isVowel(word.charAt(len - 1))) {
                vowelsStartEnd.append(word).append(" ");
            } else {
                others.append(word).append(" ");
            }
        }

        String result = (vowelsStartEnd.toString() + others.toString()).trim();
        System.out.println("Rearranged Sentence:");
        System.out.println(result);
    }

    // Main method for testing
    public static void main(String[] args) {
        System.out.println("NAME: ANVESHA");
        System.out.println("COURSE: B.TECH(CSE)");
        System.out.println("SEMESTER: 04");
        System.out.println("ROLL NUMBER: 14");
        System.out.println("UNIVERSITY ROLL NUMBER: 2394023");
        WordExample obj = new WordExample("GRAPHIC ERA HILL UNIVERSITY!");
        obj.countWord();
        obj.placeWord();
    }
}
