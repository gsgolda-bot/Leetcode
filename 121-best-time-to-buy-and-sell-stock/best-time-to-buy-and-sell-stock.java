class Solution {
    public int maxProfit(int[] prices) {
        int min = prices[0], profit =0;
        for(int curr_price : prices){
            min = Math.min(min, curr_price);
            profit = Math.max(curr_price-min,profit);
        }
        return profit;
    }
}