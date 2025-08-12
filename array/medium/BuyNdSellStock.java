public class BuyNdSellStock {
    public static int maxProfit(int[] prices) {
        int maxProfit = 0;
        int BuyPrice = prices[0];
        for (int price : prices) {
            BuyPrice = Math.min(price, BuyPrice);
            int profit = price - BuyPrice;
            maxProfit = Math.max(profit, maxProfit);
        }
        return maxProfit;
    }

    public static void main(String[] args) {
        int nums[] = { 7, 1, 5, 3, 6, 4 };
        System.out.println();
        System.out.println(maxProfit(nums));
    }
}
