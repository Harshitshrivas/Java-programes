
import java.util.Scanner;

public class mixedseris {
    @SuppressWarnings("resource")
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of terms in the series:");
        int N = sc.nextInt();

        if (N % 2 != 0) {
            System.out.println(((N + 1) / 2));
        } else {
            int n = N / 2;
            System.out.println(n * n);
        }
    }
}
// Two series are interleaved: A(n) = n and B(n) = n^2. The combined series is
// 1,1,2,4,3,9,4,16,5,25,... Given N, find the Nth term.