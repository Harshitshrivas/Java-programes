
import java.util.Scanner;

public class calculatespped {
    @SuppressWarnings("resource")
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Time  taken to cover 1000 meters in seconds:");
        double time = sc.nextInt();
        double distance = 1000;
        double spped = (distance / time) * 18.0 / 5.0;

        System.out.println("The speed is: " + spped);

    }
}
