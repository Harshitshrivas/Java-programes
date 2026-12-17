import java.util.Scanner;

public class xorcoin {
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of coins:");
        int n = sc.nextInt(); // 7

        int xor = 0;
        System.out.println("Enter the values of the coins:");
        for (int i = 0; i < n; i++) {

            int num = sc.nextInt(); // 1 1 2 2 3 3 4
            xor ^= num;
        }
        System.out.println(xor);
    }
}
