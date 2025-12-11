package lab09;

public class BinaryStringConverter {

    public static void main(String[] args) {
        try {
            System.out.println(binaryStringToInt("10101"));
            System.out.println(binaryStringToInt("1111"));
            System.out.println(binaryStringToInt("0"));
        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            System.out.println(binaryStringToInt(null));
        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            System.out.println(binaryStringToInt("102"));
        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            System.out.println(binaryStringToInt("abc"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static int binaryStringToInt(String s) {
        if (s == null) {
            throw new NullPointerException();
        }
        if (!s.matches("[01]+")) {
            throw new IllegalArgumentException();
        }
        return Integer.parseInt(s, 2);
    }
}
