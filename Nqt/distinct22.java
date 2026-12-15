
import java.util.HashSet;

public class distinct22 {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 2, 3, 1, 4 };

        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < arr.length; i++) {
            if (set.add(arr[i])) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}
