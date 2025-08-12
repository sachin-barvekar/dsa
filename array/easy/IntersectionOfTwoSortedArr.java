import java.util.ArrayList;
import java.util.List;

public class IntersectionOfTwoSortedArr {
    // brute force approach
    public static List<Integer> getIntersection(int arr1[], int arr2[]) {
        List<Integer> res = new ArrayList<>();
        int visited[] = new int[arr2.length];
        for (int i = 0; i < arr1.length; i++) {
            for (int j = 0; j < arr2.length; j++) {
                if (visited[j] == 0 && arr1[i] == arr2[j]) {
                    res.add(arr1[i]);
                    visited[j] = 1;
                    break;
                }
                if (arr2[j] > arr1[i]) // because arr is sorted
                    break;
            }
        }
        return res;
    }

    // optimal approach
    public static List<Integer> getIntersectionbyTwoPointer(int arr1[], int arr2[]) {
        List<Integer> ans = new ArrayList<>();
        int i = 0;
        int j = 0;
        int n1 = arr1.length;
        int n2 = arr2.length;
        while (i < n1 && j < n2) {
            if (arr1[i] < arr2[j]) {
                i++;
            } else if (arr1[i] > arr2[j]) {
                j++;
            } else {
                ans.add(arr1[i]);
                i++;
                j++;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int arr1[] = { 1, 2, 2, 3, 3, 4, 5, 6 };
        int arr2[] = { 2, 3, 3, 5, 6, 6, 7 };
        System.out.println();
        System.out.println(getIntersection(arr1, arr2));
        System.out.println(getIntersectionbyTwoPointer(arr1, arr2));
    }
}
