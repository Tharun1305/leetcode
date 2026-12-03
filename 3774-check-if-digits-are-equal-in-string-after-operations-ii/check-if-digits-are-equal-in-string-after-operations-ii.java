class Solution {
    static final int[][] C={
        {1,0,0,0,0},
        {1,1,0,0,0},
        {1,2,1,0,0},
        {1,3,3,1,0},
        {1,4,1,4,1}
    };
    public boolean hasSameDigits(String s) {
        int n=s.length()-2,a=0,b=0;
        for(int i=0;i<=n;++i) {
            int c=comb(n,i);
            a=(a+c*(s.charAt(i)-'0'))%10;
            b=(b+c*(s.charAt(i+1)-'0'))%10;
        }
        return a==b;
    }
    int comb(int n,int k) {
        int r2=((n&k)==k)?1:0,r5=1;
        while(n>0||k>0) {
            int x=n%5,y=k%5;
            if(y>x) {
                r5=0;
                break;
            }
            r5=r5*C[x][y]%5;
            n/=5;
            k/=5;
        }
        for(int i=0;i<10;++i)
            if(i%2==r2&&i%5==r5) return i;
        return 0;
    }
}