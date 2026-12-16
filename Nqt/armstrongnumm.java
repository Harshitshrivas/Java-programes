public class armstrongnumm {
    public static void main(String[] args) {
        int num = 153;

        int original = num;
        int count = 0;
        int temp = num;

        while (temp > 0) {
            temp /= 10;
            count++;
        }

        int sum = 0;
        temp = num;

        while (temp > 0) {
            int remainder = temp % 10;
            sum += Math.pow(remainder, count);
            temp /= 10;
        }

        if (sum == original) {
            System.out.println(original + " is an Armstrong number.");
        } else {
            System.out.println(original + " is not an Armstrong number.");
        }
    }
}
