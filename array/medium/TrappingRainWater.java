public class TrappingRainWater {
    public static int trap(int[] height) {
        int n = height.length;
        int water = 0;
        int lMaxB[] = new int[n];
        int rMaxB[] = new int[n];
        for (int i = 0; i < n; i++) {
            if (i == 0) {
                lMaxB[i] = height[i];
            } else {
                lMaxB[i] = Math.max(lMaxB[i - 1], height[i]);
            }
        }
        for (int i = n - 1; i >= 0; i--) {
            if (i == n - 1) {
                rMaxB[n - 1] = height[n - 1];
            } else {
                rMaxB[i] = Math.max(rMaxB[i + 1], height[i]);
            }
        }
        for (int i = 0; i < n; i++) {
            water += Math.min(lMaxB[i], rMaxB[i]) - height[i];
        }
        return water;
    }

    public static void main(String[] args) {
        int height[] = { 0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1 };
        System.out.println();
        System.out.println(trap(height));
    }
}
