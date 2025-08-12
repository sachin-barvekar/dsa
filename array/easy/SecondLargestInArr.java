public class SecondLargestInArr {
    public static int getSecondLargest(int arr[]) {
        int largest = arr[0];
        int sLargest = -1;

        // better approach
        // for (int i = 0; i < arr.length; i++) {
        // if (arr[i] > largest) {
        // largest = arr[i];
        // }
        // }
        // for (int i = 0; i < arr.length; i++) {
        // if (arr[i] != largest && arr[i] > sLargest) {
        // sLargest = arr[i];
        // }
        // }

        // optimal approach
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > largest) {
                sLargest = largest;
                largest = arr[i];
            } else if (arr[i] < largest && arr[i] > sLargest) {
                sLargest = arr[i];
            }
        }
        return sLargest;
    }

    public static void main(String[] args) {
        int arr[] = { 3, 2, 1, 5, 2 };
        System.out.println("output");
        System.out.println(getSecondLargest(arr));
    }
}
