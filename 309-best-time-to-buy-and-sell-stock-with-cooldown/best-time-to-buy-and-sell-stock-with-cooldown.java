class Solution {
    public int maxProfit(int[] prices) {
        int b=-prices[0],s=Integer.MIN_VALUE,c=0;
        for(int i=1;i<prices.length;++i) {
            int t=b,u=s;
            b=Math.max(b,c-prices[i]);
            s=t+prices[i];
            c=Math.max(c,u);
        }
        return Math.max(s,c);
    }
}