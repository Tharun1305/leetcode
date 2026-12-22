class Solution {
    public int findMinMoves(int[] machines) {
        int n=machines.length,sum=0;
        for(int x:machines)sum+=x;
        if(sum%n!=0)return -1;
        int avg=sum/n,bal=0,ans=0;
        for(int x:machines){
            int diff=x-avg;
            bal+=diff;
            int absBal=bal<0?-bal:bal;
            if(absBal>ans)ans=absBal;
            if(diff>ans)ans=diff;
        }
        return ans;
    }
}