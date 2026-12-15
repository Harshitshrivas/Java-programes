import java.util.Scanner;

public class coronahandshake {
    public static void main(String[] args) {
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of test cases:");
        int T = sc.nextInt();

        while (T-- > 0) {
            System.out.println("Enter the number of people:");
            int N = sc.nextInt();
            int ans = N * (N - 1) / 2;
            System.out.println("Number of handshakes: " + ans);

        }
    }
}
