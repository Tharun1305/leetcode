class Solution {
    public long countNoZeroPairs(long n) {
        char[] s=Long.toString(n).toCharArray();
        int m=s.length;
        int[] a=new int[m+1];
        for(int i=0;i<m;++i) a[i]=s[m-1-i]-'0';
        long[][][] d=new long[2][2][2];
        d[0][1][1]=1;
        for(int p=0;p<=m;++p) {
            long[][][] nd=new long[2][2][2];
            for(int c=0;c<2;++c)
                for(int x=0;x<2;++x)
                    for(int y=0;y<2;++y) {
                        long v=d[c][x][y];
                        if(v==0) continue;
                        for(int i=0;i<=9;++i) {
                            if(x==0&&i!=0||x==1&&i==0&&p==0) continue;
                            if(x==1&&i==0&&p>0||x==0&&i==0) {
                                int nx=0;
                                for(int j=0;j<=9;++j) {
                                    if(y==0&&j!=0||y==1&&j==0&&p==0) continue;
                                    if(y==1&&j==0&&p>0||y==0&&j==0) {
                                        int t=i+j+c;
                                        if(t%10==a[p]) nd[t/10][nx][0]+=v;
                                    } else {
                                        int t=i+j+c;
                                        if(t%10==a[p]) nd[t/10][nx][1]+=v;
                                    }
                                }
                            } else {
                                for(int j=0;j<=9;++j) {
                                    if(y==0&&j!=0||y==1&&j==0&&p==0) continue;
                                    int t=i+j+c;
                                    if(t%10!=a[p]) continue;
                                    int ny=y==1&&j!=0?1:0;
                                    nd[t/10][1][ny]+=v;
                                }
                            }
                        }
                    }
            d=nd;
        }
        return d[0][0][0];
    }
}