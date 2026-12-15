
import java.util.Scanner;

public class factoryproduction {
    public static void main(String[] args) {

        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of units produced in 24 days:");
        int x = sc.nextInt();
        System.out.println("Enter the number of days:");
        int D = sc.nextInt();

        int ans = x * D / 24;
        System.out.println("The factory will produce " + ans + " units in " + D + " days.");

    }
}
/*
 * Description
 * A factory produces X units in 24 days. How many units will it produce in D
 * days?
 * Sample Input
 * 48
 * 15
 * Sample Output
 * 30
 */