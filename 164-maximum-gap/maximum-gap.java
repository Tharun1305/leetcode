class Solution {
    public int maximumGap(int[] nums) {
        int n=nums.length;
        if(n<2) return 0;
        int min=nums[0],max=nums[0];
        for(int x:nums) {
            min=Math.min(min,x);
            max=Math.max(max,x);
        }
        int d=Math.max(1,(max-min)/(n-1));
        int c=(max-min)/d+1;
        int[] l=new int[c],r=new int[c];
        boolean[] v=new boolean[c];
        Arrays.fill(l,Integer.MAX_VALUE);
        Arrays.fill(r,Integer.MIN_VALUE);
        for(int x:nums) {
            int i=(x-min)/d;
            l[i]=Math.min(l[i],x);
            r[i]=Math.max(r[i],x);
            v[i]=true;
        }
        int ans=0,prev=min;
        for(int i=0;i<c;++i)
            if(v[i]) {
                ans=Math.max(ans,l[i]-prev);
                prev=r[i];
            }
        return ans;
    }
}