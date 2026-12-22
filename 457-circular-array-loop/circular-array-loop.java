class Solution {
    public boolean circularArrayLoop(int[] nums) {
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(nums[i]==0)continue;
            int slow=i,fast=i;
            boolean dir=nums[i]>0;
            while(true){
                slow=next(nums,slow,dir);
                if(slow==-1)break;
                fast=next(nums,fast,dir);
                if(fast==-1)break;
                fast=next(nums,fast,dir);
                if(fast==-1)break;
                if(slow==fast)return true;
            }
            int cur=i;
            while(nums[cur]!=0&&(nums[cur]>0)==dir){int nxt=next(nums,cur,dir);nums[cur]=0;if(nxt==-1)break;cur=nxt;}
        }
        return false;
    }
    int next(int[] nums,int i,boolean dir){
        boolean curDir=nums[i]>0;
        if(curDir!=dir)return -1;
        int n=nums.length;
        int nxt=((i+nums[i])%n+n)%n;
        if(nxt==i)return -1;
        return nxt;
    }
}