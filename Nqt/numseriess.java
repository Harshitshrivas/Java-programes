
import java.util.Scanner;

public class numseriess {
    @SuppressWarnings("resource")
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the sequence of numbers separated by spaces:" );
        String line = sc.nextLine();
        String[] arr = line.trim().split(" ");
        int n = arr.length;

        int next = (n + 1) * (n + 1) + (n + 1);
        System.out.println(next);

    }
}
/*
 * Description
 * Given a sequence following the pattern n^2 + n (e.g., 2, 6, 12, 20,...), find
 * the next term after the last given term.
 * Sample Input
 * 2 6 12 20
 * Sample Output
 * 30
 */

// Need a hint? (3)
// 1.
// Identify n from the count of terms

// 2.
// Compute (n + 1)^2 + (n + 1) to get the next term

// 3.
// Alternatively, use the pattern of differences 4,6,8,10,... and add the next
// difference