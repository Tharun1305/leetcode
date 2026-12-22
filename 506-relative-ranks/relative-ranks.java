class Solution {
    public String[] findRelativeRanks(int[] score) {
        int max=0;
        for(int s:score)if(s>max)max=s;
        int[] idx=new int[max+1];
        for(int i=0;i<score.length;++i)idx[score[i]]=i+1;
        String[] ans=new String[score.length];
        int rank=1;
        for(int i=max;i>=0;--i){
            if(idx[i]>0){
                int p=idx[i]-1;
                if(rank==1)ans[p]="Gold Medal";
                else if(rank==2)ans[p]="Silver Medal";
                else if(rank==3)ans[p]="Bronze Medal";
                else ans[p]=Integer.toString(rank);
                ++rank;
            }
        }
        return ans;
    }
}