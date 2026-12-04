
class Solution {
    public int binarySearch(int[] dp,int val) {
        int lo=0,hi=dp.length-1,res=0;
        while(lo<=hi) {
            int mid=lo+(hi-lo)/2;
            if(dp[mid]<val) {
                res=mid;
                lo=mid+1;
            } else hi=mid-1;
        }
        return res+1;
    }

    public int maxEnvelopes(int[][] envelopes) {
        Arrays.sort(envelopes,(a,b)->a[0]==b[0]?Integer.compare(b[1],a[1]):Integer.compare(a[0],b[0]));
        int[] dp=new int[envelopes.length+1];
        Arrays.fill(dp,Integer.MAX_VALUE);
        dp[0]=Integer.MIN_VALUE;
        int ans=0;
        for(int[] e:envelopes) {
            int idx=binarySearch(dp,e[1]);
            ans=Math.max(ans,idx);
            if(dp[idx]>=e[1]) dp[idx]=e[1];
        }
        return ans;
    }
}
