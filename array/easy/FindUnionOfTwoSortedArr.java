import java.util.HashSet;
import java.util.Set;
import java.util.List;
import java.util.ArrayList;

public class FindUnionOfTwoSortedArr {
    // brute force approach
    public static Set<Integer> getUnion(int arr1[], int arr2[]) {
        Set<Integer> res = new HashSet<>();
        for (int i : arr1)
            res.add(i);
        for (int i : arr2)
            res.add(i);
        return res;
    }

    // brute force approach
    public static List<Integer> getUnionbyList(int arr1[], int arr2[]) {
        List<Integer> res = new ArrayList();
        int n1 = arr1.length;
        int n2 = arr2.length;
        int i = 0;
        int j = 0;
        while (i < n1 && j < n2) {
            if (arr1[i] <= arr2[j]) {
                if (res.isEmpty() || res.get(res.size() - 1) != arr1[i]) {
                    res.add(arr1[i]);
                }
                i++;
            } else {
                if (res.isEmpty() || res.get(res.size() - 1) != arr2[j]) {
                    res.add(arr2[j]);
                }
                j++;
            }
        }
        //remaining element
        while (i < n1) {
            if (res.isEmpty() || res.get(res.size() - 1) != arr1[i]) {
                res.add(arr1[i]);
            }
            i++;
        }
        while (j < n2) {
            if (res.isEmpty() || res.get(res.size() - 1) != arr2[j]) {
                res.add(arr2[j]);
            }
            j++;
        }
        return res;
    }

    public static void main(String[] args) {
        int arr1[] = { 1, 1, 2, 3, 4, 5 };
        int arr2[] = { 2, 3, 4, 4, 5, 6 };
        System.out.println();
        System.out.println(getUnion(arr1, arr2));
        System.out.println(getUnionbyList(arr1, arr2));
    }
}
