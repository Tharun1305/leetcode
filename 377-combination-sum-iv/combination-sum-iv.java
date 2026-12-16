class Solution {
    public int combinationSum4(int[] nums,int target) {
        int[] d=new int[target+1];
        d[0]=1;
        for(int i=1;i<=target;++i)
            for(int n:nums) if(n<=i) d[i]+=d[i-n];
        return d[target];
    }
}