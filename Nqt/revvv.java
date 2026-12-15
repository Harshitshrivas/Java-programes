
public class revvv {

    static String rev(String str) { // Using Two Pointer (Without built-in reverse)

        char ch[] = str.toCharArray();
        int left = 0;
        int right = ch.length - 1;

        while (left < right) {

            char temp = ch[left];
            ch[left] = ch[right];
            ch[right] = temp;
            left++;
            right--;
        }

        return new String(ch);
    }

    public static void main(String[] args) {

        String str = "Hello World TCS";
        String rev = "";
        for (int i = str.length() - 1; i >= 0; i--) { // Using for loop
            rev += str.charAt(i);
        }
        System.out.println(rev);

        String str2 = "Harshit Shrivas";
        String ans = rev(str2);
        System.out.println(ans);
    }
}
