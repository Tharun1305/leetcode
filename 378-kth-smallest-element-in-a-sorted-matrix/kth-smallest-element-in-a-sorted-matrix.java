class Solution {
    public int kthSmallest(int[][] a,int k) {
        int n=a.length,l=a[0][0],r=a[n-1][n-1];
        while(l<r){
            int m=l+(r-l)/2,c=0,j=n-1;
            for(int i=0;i<n;i++){
                while(j>=0&&a[i][j]>m) --j;
                c+=j+1;
            }
            if(c<k) l=m+1;
            else r=m;
        }
        return l;
    }
}