class Solution {
    public boolean isScramble(String s1,String s2) {
        int n=s1.length();
        Boolean[][][] d=new Boolean[n][n][n+1];
        return solve(s1,s2,0,0,n,d);
    }
    boolean solve(String a,String b,int i,int j,int n,Boolean[][][] d) {
        if(a.substring(i,i+n).equals(b.substring(j,j+n))) return true;
        if(d[i][j][n]!=null) return d[i][j][n];
        int[] c=new int[26];
        for(int k=0;k<n;++k) {
            ++c[a.charAt(i+k)-'a'];
            --c[b.charAt(j+k)-'a'];
        }
        for(int x:c) if(x!=0) return d[i][j][n]=false;
        for(int k=1;k<n;++k) {
            if(solve(a,b,i,j,k,d)&&solve(a,b,i+k,j+k,n-k,d)||solve(a,b,i,j+n-k,k,d)&&solve(a,b,i+k,j,n-k,d))
                return d[i][j][n]=true;
        }
        return d[i][j][n]=false;
    }
}