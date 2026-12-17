
import java.util.Scanner;

public class digitsumsingle {
    @SuppressWarnings("resource")
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to calculate its single digit sum:");
        int num = sc.nextInt();

        while (num >= 10) {

            int sum = 0;

            while (num > 0) {
                int remainder = num % 10;
                sum += remainder;
                num /= 10;
            }
            num = sum;
        }
        System.out.println("The single digit sum is: " + num);
    }
}
