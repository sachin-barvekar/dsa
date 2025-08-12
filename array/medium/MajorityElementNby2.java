import java.util.HashMap;
import java.util.Map;

public class MajorityElementNby2 {
    public static int majorityElementBrute(int[] nums) {
        if (nums.length == 1) {
            return nums[0];
        }
        for (int i = 0; i < nums.length - 1; i++) {
            int cnt = 1;
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] == nums[j]) {
                    cnt++;
                }
            }
            if (cnt > (nums.length / 2)) {
                return nums[i];
            }
        }

        return -1;
    }

    public static int majorityElementBetter(int[] nums) {
        Map<Integer, Integer> mpp = new HashMap<>();
        for (int el : nums) {
            mpp.put(el, mpp.getOrDefault(el, 0) + 1);
        }
        for (Map.Entry<Integer, Integer> entry : mpp.entrySet()) {
            if (entry.getValue() > nums.length / 2) {
                return entry.getKey();
            }
        }

        return -1;
    }

    public static int majorityElementOptimal(int[] nums) {// boyer - moore voting algorithm
        int el = 0;
        int cnt = 0;
        int n = nums.length;
        // step 1
        for (int i = 0; i < n; i++) {
            if (cnt == 0) {
                cnt++;
                el = nums[i];
            } else if (nums[i] == el) {
                cnt++;
            } else {
                cnt--;
            }
        }
        // step 2
        int cnt1 = 0;
        for (int i = 0; i < n; i++) {
            if (nums[i] == el) {
                cnt1++;
            }
        }
        if (cnt1 > n / 2) {
            return el;
        }

        return -1;
    }

    public static void main(String[] args) {
        int nums[] = { 8, 8, 7, 7, 7 };
        System.out.println();
        System.out.println(majorityElementBrute(nums));
        System.out.println(majorityElementBetter(nums));
        System.out.println(majorityElementOptimal(nums));
    }
}
