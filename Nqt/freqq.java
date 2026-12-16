
import java.util.HashMap;

public class freqq {
    public static void main(String[] args) {
        int num[] = {1, 2, 2, 3, 1, 4};

        HashMap<Integer , Integer> map = new HashMap<>();
        for(int arr : num){
           map.put(arr, map.getOrDefault(arr, 0) + 1);
        }
        System.out.println(map);
    }
}
