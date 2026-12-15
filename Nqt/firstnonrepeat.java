
import java.util.HashMap;

public class firstnonrepeat {

    static char first(String str) {

        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (map.get(ch) == 1) {
                return ch;
            }
        }
        return '$';
    }

    public static void main(String[] args) {
        String str = "aabbcde";

        char ans = first(str);
        if (ans == '$') {
            System.out.println(-1);
        } else {
            System.out.println("First non-repeating character is: " + ans);
        }
    }
}
