public class RightRotateArrByKPlace {
    public static void rightRotateByKPlace(int arr[], int k){
        int temp[] = new int[k];
        int n=arr.length;
        k=k % n; // Handle cases where k is greater than n
        for(int i=0; i<k;i++){
            temp[i] = arr[n - k + i]; // Store the last k elements in temp
        }
        // shifting elements
        for(int i=n-1;i>=k;i--){
            arr[i]=arr[i-k];
        }
        // put back into original array
        for(int i=0;i<k;i++){
            arr[i]=temp[i];
        }
    }

    public static void rightRotateOptimal(int arr[], int k) {
        int n = arr.length;
        k = k % n; // Handle cases where k is greater than n
        reverse(arr, 0, n - 1);
        reverse(arr, 0, k - 1);
        reverse(arr, k, n - 1);
    }

    private static void reverse(int arr[], int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5 };
        int k = 2;
        // rightRotateOptimal(arr, k);
        rightRotateByKPlace(arr, k);
        System.out.println();
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }

}
