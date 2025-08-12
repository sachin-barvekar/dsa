class LargestInArr {
    public static int getLargest(int arr[]) {
        int larget = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > larget) {
                larget = arr[i];
            }
        }
        return larget;
    }

    public static void main(String[] args) {
        int arr[] = { 3, 2, 1, 5, 2 };
        System.out.println(getLargest(arr));
    }
}