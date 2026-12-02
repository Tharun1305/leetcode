class Solution {
    public int countDigitOne(int n) {
        long ans=0;
        for(long m=1;m<=n;m*=10) {
            long a=n/m,b=n%m;
            ans+=(a+8)/10*m;
            if(a%10==1) ans+=b+1;
        }
        return (int)ans;
    }
}