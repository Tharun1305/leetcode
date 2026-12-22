class Solution {
    public int maxCoins(int[] nums) {
        int n=nums.length;
        int[] a=new int[n+2];
        a[0]=a[n+1]=1;
        for(int i=0;i<n;i++) a[i+1]=nums[i];
        int[][] d=new int[n+2][n+2];
        for(int l=n;l>=1;l--)
            for(int r=l;r<=n;r++)
                for(int k=l;k<=r;k++)
                    d[l][r]=Math.max(d[l][r],a[l-1]*a[k]*a[r+1]+d[l][k-1]+d[k+1][r]);
        return d[1][n];
    }
}