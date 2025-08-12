public class SortOs1s2s {
    public static void sortColorsBrute(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n - 1; i++) {
            // Last i elements are already in place
            for (int j = 0; j < n - i - 1; j++) {
                if (nums[j] > nums[j + 1]) {
                    // Swap nums[j] and nums[j + 1]
                    int temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;
                }
            }
        }
    }

    public static void sortColorsBetter(int[] nums) {
        int cnt0 = 0;
        int cnt1 = 0;
        int cnt2 = 0;
        for (int el : nums) {
            if (el == 0)
                cnt0++;
            else if (el == 1)
                cnt1++;
            else
                cnt2++;
        }
        for (int i = 0; i < cnt0; i++) {
            nums[i] = 0;
        }
        for (int i = cnt0; i < cnt0 + cnt1; i++) {
            nums[i] = 1;
        }
        for (int i = cnt0 + cnt1; i < cnt0 + cnt1 + cnt2; i++) {
            nums[i] = 2;
        }
    }
    // dutch national flag algo
    public static void sortColorsOptimal(int[] nums) {
        int n = nums.length;
        int low = 0;
        int mid = 0;
        int high = n - 1;
        while (mid <= high) {
            if (nums[mid] == 0) {
                int temp = nums[mid];
                nums[mid] = nums[low];
                nums[low] = temp;
                mid++;
                low++;
            } else if (nums[mid] == 1) {
                mid++;
            } else {
                int temp = nums[mid];
                nums[mid] = nums[high];
                nums[high] = temp;
                high--;
            }
        }
    }

    public static void main(String[] args) {
        int nums[] = { 0, 1, 1, 0, 1, 2, 1, 2, 0, 0, 2 };
        sortColorsBrute(nums);
        // sortColorsBetter(nums);
        // sortColorsOptimal(nums);
        System.out.println();
        for (int el : nums) {
            System.out.print(el + ",");
        }
    }
}
