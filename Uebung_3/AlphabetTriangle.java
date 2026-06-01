/**
 * @author Frederic Wahl
 */
public class AlphabetTriangle {

    public static void main(String[] args) {
        for (int i = 1; i <= 26; i++) {
            System.out.println(createLine(i));
        }
    }

    public static String createLine(int count) {
        if (count > 26) {
            count = 26;
        }
        String line = "";
        for (int i = 0; i < count; i++) {
            if (i > 0) {
                line += " ";
            }
            line += (char) ('A' + i);
        }
        return line;
    }
}
