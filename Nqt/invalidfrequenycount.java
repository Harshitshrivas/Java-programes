
import java.util.HashMap;
import java.util.Scanner;

public class invalidfrequenycount {
    @SuppressWarnings("resource")
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string to count the frequency of words (no digits allowed):");
        String str = sc.nextLine();  // apple banana mango apple orange banana apple mango banana apple orange

        for (int i = 0; i < str.length(); i++) { // Check for digits in the string
            if (Character.isDigit(str.charAt(i))) {
                System.out.println("Invalid");
                return;
            }
        }

        HashMap<String, Integer> map = new HashMap<>();

        String[] arr = str.trim().split("\\s+"); // Split the string into words

        for (String word : arr) { // Count frequency
            map.put(word, map.getOrDefault(word, 0) + 1);
        }

        for (String word : map.keySet()) { // Print frequency
            System.out.println(word + " : " + map.get(word));
        }
    }
}
