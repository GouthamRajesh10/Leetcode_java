class Solution {
    public int maxProfit(int[] arr) {
        int minPrice = Integer.MAX_VALUE;
        int maxPrice = 0;
        for (int price : arr) {
            if (price < minPrice) {
                minPrice = price;
            }
            int profit = price - minPrice;
            if (profit > maxPrice) {
                maxPrice = profit;
            }
        }
        return maxPrice;
    }
}