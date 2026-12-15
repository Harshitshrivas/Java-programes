public class sortt0_1_2 {
    public static void main(String[] args) {
        int arr[] = { 0, 1, 2, 1, 0, 2 };

        int low = 0;
        int mid = 0;
        int high = arr.length - 1;

        while (mid <= high) {

            switch (arr[mid]) {
                case 0 -> {
                    int temp = arr[mid];
                    arr[mid] = arr[low];
                    arr[low] = temp;
                    low++;
                    mid++;
                }
                case 1 -> mid++;
                default -> {
                    int temp2 = arr[high];
                    arr[high] = arr[mid];
                    arr[mid] = temp2;
                    high--;
                }
            }
        }
        for (int i = 0; i < arr.length; i++) { // Time complexity is O(n) and space complexity is O(1)
            System.out.print(arr[i] + " ");
        }

    }
}
