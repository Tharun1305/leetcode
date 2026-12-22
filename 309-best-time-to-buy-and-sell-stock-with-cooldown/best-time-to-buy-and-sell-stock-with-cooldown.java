class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int buy=-prices[0],sell=0,prev=0;
        for(int i=1;i<n;i++){
            int t=sell;
            sell=Math.max(sell,buy+prices[i]);
            buy=Math.max(buy,prev-prices[i]);
            prev=t;
        }
        return sell;
    }
}