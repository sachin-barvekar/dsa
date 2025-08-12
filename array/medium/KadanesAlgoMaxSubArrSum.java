public class KadanesAlgoMaxSubArrSum {
    public static int maxSubArray(int[] nums) {
        int ms = Integer.MIN_VALUE;
        int cs = 0;
        for (int el : nums) {
            cs = cs + el;
            ms = Math.max(ms, cs);
            if (cs < 0) {
                cs = 0;
            }
        }
        return ms;
    }

    public static void maxSubArrayPrint(int[] nums) {
        int ms = Integer.MIN_VALUE;
        int cs = 0;
        int ansStart = -1;
        int ansEnd = -1;
        int start = -1;
        for (int i = 0; i < nums.length; i++) {
            if (cs == 0) {
                start = i;
            }
            cs = cs + nums[i];
            if (cs > ms) {
                ansStart = start;
                ansEnd = i;
                ms = cs;
            }
            if (cs < 0) {
                cs = 0;
            }

        }
        for (int i = ansStart; i <= ansEnd; i++) {
            System.out.print(nums[i]);
        }

    }

    public static void main(String[] args) {
        int arr[] = { -2, -3, 4, -1, -2, 1, 5, -3 };
        System.out.println();
        System.out.print(maxSubArray(arr));
        System.out.println("output");
        maxSubArrayPrint(arr);
    }
}
