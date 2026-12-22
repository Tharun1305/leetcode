class Solution {
    public int maxProfit(int k,int[] prices) {
        int n=prices.length;
        if(n<2||k==0) return 0;
        if(k>=n/2) {
            int a=0;
            for(int i=1;i<n;++i)
                if(prices[i]>prices[i-1]) a+=prices[i]-prices[i-1];
            return a;
        }
        int[] buy=new int[k+1],sell=new int[k+1];
        Arrays.fill(buy,Integer.MIN_VALUE);
        for(int x:prices)
            for(int j=1;j<=k;++j) {
                buy[j]=Math.max(buy[j],sell[j-1]-x);
                sell[j]=Math.max(sell[j],buy[j]+x);
            }
        return sell[k];
    }
}