class Solution {
    public boolean isInterleave(String s1,String s2,String s3) {
        int m=s1.length(),n=s2.length();
        if(m+n!=s3.length()) return false;
        boolean[] d=new boolean[n+1];
        d[0]=true;
        for(int j=1;j<=n;++j) d[j]=d[j-1]&&s2.charAt(j-1)==s3.charAt(j-1);
        for(int i=1;i<=m;++i) {
            d[0]=d[0]&&s1.charAt(i-1)==s3.charAt(i-1);
            for(int j=1;j<=n;++j)
                d[j]=(d[j]&&s1.charAt(i-1)==s3.charAt(i+j-1))||(d[j-1]&&s2.charAt(j-1)==s3.charAt(i+j-1));
        }
        return d[n];
    }
}