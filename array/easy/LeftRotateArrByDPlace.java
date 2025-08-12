import java.util.ArrayList;
import java.util.List;

public class LeftRotateArrByDPlace {
    public static void LeftRotateArrbyDPlace(int arr[], int d) {
        List<Integer> temp = new ArrayList<>();
        for (int i = 0; i < d; i++) {
            temp.add(arr[i]);
        }
        for (int i = d; i < arr.length; i++) {
            arr[i - d] = arr[i];
        }
        // int j=0;
        for (int i = arr.length - d; i < arr.length; i++) {
            // arr[i]=temp.get(j);
            // j++;
            arr[i] = temp.get(i - (arr.length - d));
        }

    }

    public static void main(String[] args) {
        int nums[] = { 1, 2, 3, 4, 5, 6, 7 };
        int d = 3;
        LeftRotateArrbyDPlace(nums, d);
        System.out.println();
        for (int i = 0; i < nums.length; i++) {
            System.out.print(nums[i]);
        }
    }
}
