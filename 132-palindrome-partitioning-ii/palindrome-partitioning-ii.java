class Solution {
    public int minCut(String s) {
        int n=s.length();
        boolean[][] p=new boolean[n][n];
        for(int i=n-1;i>=0;--i) {
            for(int j=i;j<n;++j) {
                if(s.charAt(i)==s.charAt(j)&&(j-i<2||p[i+1][j-1]))
                    p[i][j]=true;
            }
        }
        int[] d=new int[n];
        for(int i=0;i<n;++i) {
            d[i]=i;
            if(p[0][i]) d[i]=0;
            else {
                for(int j=0;j<i;++j)
                    if(p[j+1][i])
                        d[i]=Math.min(d[i],d[j]+1);
            }
        }
        return d[n-1];
    }
}