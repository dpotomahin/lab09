package lab09;

public class WordCounter {

    public static void main(String[] args) {
        String testString = "The user with the nickname koala757677 this month left 3 times more comments than the user with the nickname croco181dile181920 4 months ago";
        
        try {
            System.out.println(countWords(testString)); 
        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            System.out.println(countWords("Pure words only"));
        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            System.out.println(countWords(null));
        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            System.out.println(countWords("123 456 mixed123"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static int countWords(String s) {
        if (s == null) {
            throw new NullPointerException();
        }
        if (s.trim().isEmpty()) {
            return 0;
        }

        String[] tokens = s.split("\\s+");
        int count = 0;

        for (String token : tokens) {
            if (token.matches("^[a-zA-Z]+$")) {
                count++;
            }
        }
        return count;
    }
}
