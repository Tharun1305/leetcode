
class Solution {
    public int maxSumSubmatrix(int[][] matrix,int k) {
        int m=matrix.length,n=matrix[0].length,ans=Integer.MIN_VALUE;
        if(m>n) {
            int[][] temp=new int[n][m];
            for(int i=0;i<m;++i)
                for(int j=0;j<n;++j)
                    temp[j][i]=matrix[i][j];
            matrix=temp;
            m=matrix.length;
            n=matrix[0].length;
        }
        for(int i=0;i<m;++i) {
            int[] sum=new int[n];
            for(int j=i;j<m;++j) {
                for(int c=0;c<n;++c) sum[c]+=matrix[j][c];
                TreeSet<Integer> set=new TreeSet<>();
                set.add(0);
                int cur=0;
                for(int val:sum) {
                    cur+=val;
                    Integer x=set.ceiling(cur-k);
                    if(x!=null) ans=Math.max(ans,cur-x);
                    if(ans==k) return k;
                    set.add(cur);
                }
            }
        }
        return ans;
    }
}
