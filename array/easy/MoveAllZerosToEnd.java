import java.util.ArrayList;
import java.util.List;

public class MoveAllZerosToEnd {
    public static List<Integer> MoveAllZerosToend(int arr[]) {
        List<Integer> temp = new ArrayList<>();
        // step 1
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                temp.add(arr[i]);
            }
        }
        // step 2
        for (int i = 0; i < temp.size(); i++) {
            arr[i] = temp.get(i);
        }
        // step 3
        int zeroth = temp.size();
        for (int i = zeroth; i < arr.length; i++) {
            arr[i] = 0;
        }
        return temp;
    }

    public static void moveAllZeroToEndOptimal(int arr[]) {
        int j = -1;
        // step 1: find first 0 element
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {
                j = i;
                break;
            }
        }
        // if no zero element
        if (j == -1)
            return;
        // step 2 : swap if i is non zero
        for (int i = j + 1; i < arr.length; i++) {
            if (arr[i] != 0) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                j++;
            }
        }
    }

    public static void main(String[] args) {
        int arr[] = { 1, 0, 2, 3, 2, 0, 0, 4, 5 };
        System.out.println();
        // System.out.println(MoveAllZerosToend(arr));
        moveAllZeroToEndOptimal(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
        }
    }
}
