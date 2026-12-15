
public class strrevreree {
    public static void main(String[] args) {
        String str = "Hello World TCS";

        String arr[] = str.split(" ");

        for (String s : arr) {
            String rev = "";

            for (int i = s.length() - 1; i >= 0; i--) {
                rev += s.charAt(i);
            }

            System.out.print(rev + " ");
        }
    }
}
