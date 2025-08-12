import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicatesFromSortedArr {
    public static Set<Integer> getUniqueElement(int arr[]) {
        Set<Integer> a = new HashSet();
        for (int i = 0; i < arr.length; i++) {
            a.add(arr[i]);
        }
        return a;
    }

    public static int getUniqueElementByTwoPointer(int arr[]) {
        int i = 0;
        for (int j = 1; j < arr.length; j++) {
            if (arr[i] != arr[j]) {
                arr[i + 1] = arr[j];
                i++;
            }
        }
        return i + 1;
    }

    public static void main(String[] args) {
        int arr[] = { 1, 1, 2, 2, 2, 3, 3, 4 };
        System.out.println("output");
        System.out.println(getUniqueElement(arr));
        System.out.println(getUniqueElementByTwoPointer(arr));
    }
}
