class Solution {
    public boolean find132pattern(int[] nums) {
        int n=nums.length,kVal=Integer.MIN_VALUE,top=n;
        int[] stack=new int[n];
        for(int i=n-1;i>=0;i--){
            if(nums[i]<kVal)return true;
            while(top<n&&stack[top]<nums[i])kVal=stack[top++];
            stack[--top]=nums[i];
        }
        return false;
    }
}