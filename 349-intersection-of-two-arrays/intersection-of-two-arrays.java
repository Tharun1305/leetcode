class Solution {
    public int[] intersection(int[] nums1,int[] nums2) {
        Set<Integer> s=new HashSet<>();
        for(int n:nums1) s.add(n);
        int[] a=new int[Math.min(nums1.length,nums2.length)];
        int k=0;
        for(int n:nums2) if(s.remove(n)) a[k++]=n;
        return Arrays.copyOf(a,k);
    }
}