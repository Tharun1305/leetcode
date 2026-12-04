class Solution {
    public int[] maxNumber(int[] nums1,int[] nums2,int k) {
        int n=nums1.length,m=nums2.length;
        int[] ans=new int[k];
        for(int i=Math.max(0,k-m);i<=k&&i<=n;++i) {
            int[] cur=merge(maxArray(nums1,i),maxArray(nums2,k-i),k);
            if(greater(cur,0,ans,0)) ans=cur;
        }
        return ans;
    }
    private int[] merge(int[] a,int[] b,int k) {
        int[] ans=new int[k];
        for(int i=0,j=0,r=0;r<k;++r)
            ans[r]=greater(a,i,b,j)?a[i++]:b[j++];
        return ans;
    }
    private boolean greater(int[] a,int i,int[] b,int j) {
        while(i<a.length&&j<b.length&&a[i]==b[j]) {
            ++i;
            ++j;
        }
        return j==b.length||(i<a.length&&a[i]>b[j]);
    }
    private int[] maxArray(int[] nums,int k) {
        int n=nums.length;
        int[] ans=new int[k];
        for(int i=0,j=0;i<n;++i) {
            while(n-i+j>k&&j>0&&ans[j-1]<nums[i]) --j;
            if(j<k) ans[j++]=nums[i];
        }
        return ans;
    }
}