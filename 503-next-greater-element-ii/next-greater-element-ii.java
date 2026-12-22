class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n=nums.length;
        int[] ans=new int[n];
        java.util.Arrays.fill(ans,-1);
        int[] st=new int[n*2];
        int top=-1;
        for(int i=n*2-1;i>=0;--i){
            int x=nums[i%n];
            while(top>=0&&nums[st[top]]<=x)--top;
            if(i<n&&top>=0)ans[i]=nums[st[top]];
            st[++top]=i%n;
        }
        return ans;
    }
}