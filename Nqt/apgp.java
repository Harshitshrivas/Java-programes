
import java.util.Scanner;

public class apgp {
    @SuppressWarnings("resource")
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the type of sequence (AP for Arithmetic Progression, GP for Geometric Progression):");
        String type = sc.nextLine();
        System.out.println("Enter the first term (A), common difference/ratio (D), and number of terms (N):");
        int A = sc.nextInt();
        int D = sc.nextInt();
        int N = sc.nextInt();

        long ans = 0;

        if (type.equals("AP")) {
            ans = A + (N - 1) * D;
        } else if (type.equals("GP")) {
            ans = (long) (A * Math.pow(D, N - 1));
        }

        System.out.println(ans);
    }
}
