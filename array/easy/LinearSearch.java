public class LinearSearch {
    public static int getTargetIndex(int arr[], int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target)
                return i;
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println("output");
        int arr[] = { 6, 7, 8, 4, 1 };
        int target = 4;
        System.out.println(getTargetIndex(arr, target));
    }
}
