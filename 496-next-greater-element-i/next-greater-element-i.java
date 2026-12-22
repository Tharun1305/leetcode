class Solution {
    public int[] nextGreaterElement(int[] nums1,int[] nums2) {
        int[] map=new int[10001];
        int[] st=new int[nums2.length];
        int top=-1;
        for(int i=nums2.length-1;i>=0;--i){
            int x=nums2[i];
            while(top>=0&&st[top]<=x)--top;
            map[x]=top>=0?st[top]:-1;
            st[++top]=x;
        }
        int[] ans=new int[nums1.length];
        for(int i=0;i<nums1.length;++i)ans[i]=map[nums1[i]];
        return ans;
    }
}