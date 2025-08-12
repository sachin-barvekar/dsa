import java.util.ArrayList;
import java.util.List;

public class LeadersElInArr {
    public static List<Integer> leaders(int[] nums) {
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            int pickEl = nums[i];
            boolean isSmall = true;
            for (int j = i + 1; j < nums.length; j++) {
                if (pickEl < nums[j])
                    isSmall = false;
                break;
            }
            if (isSmall)
                res.add(pickEl);
        }
        return res;
    }

    public static List<Integer> leadersOptimal(int[] nums) {
        List<Integer> res = new ArrayList<>();
        int maxi = Integer.MIN_VALUE;
        for (int i = nums.length - 1; i >= 0; i--) {
            if (nums[i] > maxi) {
                res.add(nums[i]);
                maxi = nums[i];
            }
        }
        return res;
    }

    public static void main(String[] args) {
        int arr[] = { 16, 17, 4, 3, 5, 2 };
        // List<Integer> leaders = leaders(arr);
        List<Integer> leaders = leadersOptimal(arr);
        System.out.println("Leaders in the array are: " + leaders);
    }
}
