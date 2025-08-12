import java.util.HashMap;
import java.util.Map;
import java.util.Arrays;

class TwoSum {
    public static int[] twoSumBrute(int[] nums, int target) {
        for (int i = 0; i < nums.length - 1; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[] { i, j };
                }
            }
        }
        return new int[] { -1, -1 };
    }

    public static int[] twoSumBetter(int[] nums, int target) {
        Map<Integer, Integer> mpp = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int b = nums[i];
            int more = target - b;
            if (mpp.containsKey(more)) {
                return new int[] { mpp.get(more), i };
            }
            mpp.put(b, i);
        }
        return new int[] { -1, -1 };
    }

    public static int[] twoSumOptimal(int[] nums, int target) {
        int s = 0;
        int e = nums.length - 1;
        Arrays.sort(nums);
        while (s < e) {
            if (nums[s] + nums[e] == target)
                return new int[] { s, e };
            else if (nums[s] + nums[e] > target)
                e--;
            else
                s++;
        }
        return new int[] { -1, -1 };
    }

    public static void main(String[] args) {
        int nums[] = { 2, 7, 11, 15 };
        int target = 9;
        System.out.println("output");
        System.out.println(Arrays.toString(twoSumBrute(nums, target))); // This does not print the actual contents of
                                                                        // the array, it prints something like
                                                                        // [I@<hashcode> because you're printing an
                                                                        // array object directly.Used Arrays.toString()
                                                                        // to print the int[] result
        System.out.println(Arrays.toString(twoSumBetter(nums, target)));
        System.out.println(Arrays.toString(twoSumOptimal(nums, target)));
    }
}