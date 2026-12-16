
import java.util.Scanner;

public class leapyearrr {
    @SuppressWarnings("resource")
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a year to check if it is a leap year:");
        int Y = sc.nextInt();  // 2024

        if((Y % 4 == 0 && Y % 100 != 0) || Y % 400 == 0){
            System.out.println("Y is a leap year.");
        }else{
            System.out.println("Y is not a leap year.");
        }
    }
}
