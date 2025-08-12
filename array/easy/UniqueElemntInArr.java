public class UniqueElemntInArr {
    public static int singleNumberByBrute(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            int cnt = 0;
            for (int j = 0; j < nums.length; j++) {
                if (num == nums[j]) {
                    cnt++;
                }
                if (cnt >= 2) {
                    break;
                }
            }
            if (cnt == 1)
                return num;
        }
        return -1;
    }

    public static int singleNumberByBetter(int[] nums) {
        int maxi = nums[0];
        for (int el : nums) {
            maxi = Math.max(maxi, el);
        }
        int auxArr[] = new int[maxi + 1];
        for (int el : nums) {
            auxArr[el] = auxArr[el] + 1;
        }
        for (int i = 1; i < auxArr.length; i++) {
            if (auxArr[i] == 1)
                return i;
        }
        return -1;
    }

    public static int singleNumberByOptimal(int[] nums) {
        int res = 0;
        for (int el : nums) {
            res = res ^ el;
        }
        return res;
    }

    public static void main(String[] args) {
        int arr[] = { 4, 1, 2, 1, 2, 4, 5 };
        System.out.println();
        System.out.println(singleNumberByBrute(arr));
        System.out.println(singleNumberByBetter(arr));
        System.out.println(singleNumberByOptimal(arr));
    }
}
