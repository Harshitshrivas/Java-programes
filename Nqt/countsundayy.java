
import java.util.Scanner;

public class countsundayy {
    @SuppressWarnings("resource")
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the starting day of the week (mon, tue, wed, thur, fri, sat, sun):");
        String day = sc.nextLine();
        System.out.println("Enter the number of days:");
        int days = sc.nextInt();

        String week[] = { "mon", "tue", "wed", "thur", "fri", "sat", "sun" };

        int start = 0;
        for (int i = 0; i < week.length; i++) {
            if (week[i].equals(day)) {
                start = i;
                break;
            }
        }

        int count = 0;
        for (int i = 0; i <= days; i++) {

            if ((start + i - 1) % 7 == 6) {
                count++;
            }
        }
        System.out.println("Number of Sundays: " + count);
    }
}
