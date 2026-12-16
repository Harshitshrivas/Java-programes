public class missssingnum {
    public static void main(String[] args) {
        int arr[] = {0 , 1 , 2, 4, 5};
        int n = arr.length;
        int totalsum = n * (n+1)/2;
        int actualsum = 0;

        for(int i=0; i<n; i++){
            actualsum += arr[i];
        }

        System.out.println("Missing number is: " + (totalsum - actualsum));
    }
}
