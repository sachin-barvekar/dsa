public class LeftRotateArrByOnePlace {
    public static void LeftRotateArrbyOnePlace(int arr[]) {
        int firstElement = arr[0];
        for (int i = 1; i < arr.length; i++) {
            arr[i-1] = arr[i];
        }
        arr[arr.length - 1] = firstElement;
    }

    public static void main(String[] args) {
        int nums[] = { 1, 2, 3, 4, 5, 6, 7 };
        LeftRotateArrbyOnePlace(nums);
        System.out.println();
        for (int i = 0; i < nums.length; i++) {
            System.out.print(nums[i]);
        }
    }
}
