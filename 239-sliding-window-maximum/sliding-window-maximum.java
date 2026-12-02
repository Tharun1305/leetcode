class Solution {
    public int[] maxSlidingWindow(int[] nums,int k) {
        int n=nums.length;
        int[] r=new int[n-k+1],q=new int[n];
        int l=0,h=0;
        for(int i=0;i<n;++i) {
            while(l<h&&q[l]<=i-k) ++l;
            while(l<h&&nums[q[h-1]]<=nums[i]) --h;
            q[h++]=i;
            if(i>=k-1) r[i-k+1]=nums[q[l]];
        }
        return r;
    }
}