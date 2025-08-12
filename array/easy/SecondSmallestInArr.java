public class SecondSmallestInArr {
    public static int getSecondSmallest(int arr[]) {
        int smallest = arr[0];
        int sSmallest = Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < smallest) {
                sSmallest = smallest;
                smallest = arr[i];
            } else if (arr[i] < sSmallest && arr[i] != smallest) {
                sSmallest = arr[i];
            }
        }
        return sSmallest;
    }

    public static void main(String[] args) {
        int arr[] = { 3, 2, 1, 5, 2,0,0,0,1 };
        System.out.println("output");
        System.out.println(getSecondSmallest(arr));
    }
}