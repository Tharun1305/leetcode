class Solution {
    public int kthSmallest(int[][] matrix,int k) {
        int n=matrix.length,l=matrix[0][0],r=matrix[n-1][n-1];
        while(l<r) {
            int m=l+(r-l)/2,c=0;
            for(int i=0;i<n;++i) {
                int j=n-1;
                while(j>=0&&matrix[i][j]>m) --j;
                c+=j+1;
            }
            if(c<k) l=m+1;
            else r=m;
        }
        return l;
    }
}