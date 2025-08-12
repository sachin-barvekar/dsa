public class MissingNoInArr {
    // brute force approach
    public static int getMissingNo(int arr[], int n) {
        for (int i = 1; i <= n; i++) { // pick element
            int flag = 0;
            for (int j = 0; j < arr.length; j++) { // search
                if (i == arr[j]) {
                    flag = 1;
                    break;
                }
            }
            if (flag == 0)
                return i;
        }
        return -1;
    }

    // better
    public static int getMissingNoByAuxArr(int arr[], int n) {
        int auxArr[] = new int[n + 1];
        for (int i = 0; i < arr.length; i++) {
            auxArr[arr[i]] = 1;
        }
        for (int i = 1; i < auxArr.length; i++) {
            if (auxArr[i] == 0)
                return i;
        }
        return -1;
    }

    // optimal
    public static int getMissingNoByOptimal(int arr[], int n) {
        // int total_sum = (n*(n+1))/2;
        // int sum=0;
        // for(int i=0;i<nums.length;i++){
        // sum=sum+nums[i];
        // }
        // return total_sum-sum;
        int xor1 = 0;
        int xor2 = 0;
        for (int i = 0; i < arr.length; i++) {
            xor2 = xor2 ^ arr[i];
            xor1 = xor1 ^ (i + 1);
        }
        xor1 = xor1 ^ n;
        return xor1 ^ xor2;
    }

    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 5, 6, 7, 8, 10 };
        int N = 10;
        System.out.println();
        System.out.println(getMissingNo(arr, N));
        System.out.println(getMissingNoByAuxArr(arr, N));
        System.out.println(getMissingNoByOptimal(arr, N));

    }
}
