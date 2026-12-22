class Solution {
    public void wiggleSort(int[] nums) {
        int[] a=nums.clone();
        Arrays.sort(a);
        int n=nums.length,i=(n+1)/2-1,j=n-1;
        for(int k=0;k<n;k++)
            nums[k]=(k%2==0)?a[i--]:a[j--];
    }
}