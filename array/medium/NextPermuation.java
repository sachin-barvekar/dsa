public class NextPermuation {
    public static void nextPermutation(int[] nums) {
        int index = -1;
        int n = nums.length;
        // finding break point
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] < nums[i + 1]) {
                index = i;
                break;
            }
        }

        // if index does not change then just reverse original array
        if (index == -1) {
            int left = 0;
            int right = n - 1;
            while (left < right) {
                int temp = nums[left];
                nums[left] = nums[right];
                nums[right] = temp;
                left++;
                right--;
            }
        } else {
            // swap index element to closely greater el than index
            for (int i = n - 1; i > index; i--) {
                if (nums[index] < nums[i]) {
                    int temp = nums[index];
                    nums[index] = nums[i];
                    nums[i] = temp;
                    break;
                }
            }
            // swap remaining list start from index+1
            int left = index + 1;
            int right = n - 1;
            while (left < right) {
                int temp = nums[left];
                nums[left] = nums[right];
                nums[right] = temp;
                left++;
                right--;
            }
        }
    }
    public static void main(String[] args) {
        int arr[] = { 1, 2, 3 };
        nextPermutation(arr);
        System.out.println("Next permutation is: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
