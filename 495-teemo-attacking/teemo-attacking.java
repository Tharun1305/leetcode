class Solution {
    public int findPoisonedDuration(int[] timeSeries,int duration) {
        int n=timeSeries.length,ans=0;
        for(int i=0;i<n-1;++i){
            int d=timeSeries[i+1]-timeSeries[i];
            ans+=d<duration?d:duration;
        }
        return ans+duration;
    }
}