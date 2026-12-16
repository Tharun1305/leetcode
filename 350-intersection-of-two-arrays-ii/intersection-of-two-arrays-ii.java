class Solution {
    public int[] intersect(int[] nums1,int[] nums2) {
        int[] c=new int[1001],r=new int[Math.min(nums1.length,nums2.length)];
        for(int n:nums1) ++c[n];
        int k=0;
        for(int n:nums2) if(c[n]>0) {
            r[k++]=n;
            --c[n];
        }
        return Arrays.copyOf(r,k);
    }
}