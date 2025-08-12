import java.util.Arrays;

public class KthLargestElInArr {
    public static int findKthLargest(int[] nums, int k) {
        Arrays.sort(nums); // Sort the array
        return nums[nums.length - k]; // Return the kth largest element
    }

    public static void main(String[] args) {
        int arr[] = { 3, 2, 1, 5, 5, 6, 4 };
        int k = 3; // Find the 2nd largest element
        System.out.println("The " + k + "th largest element is: " + findKthLargest(arr, k));
    }
}
