public class MaxConsecutiveOnes {
    public static int findMaxConsecutiveOnes(int[] nums) {
        int count = 0;
        int temp = 0;
        for (int el : nums) {
            if (el == 1) {
                temp++;
                count = Math.max(temp, count);
            } else {
                temp = 0;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int arr[] = { 1, 1, 0, 1, 1, 1, 1 };
        System.out.println();
        System.out.println(findMaxConsecutiveOnes(arr));
    }
}
