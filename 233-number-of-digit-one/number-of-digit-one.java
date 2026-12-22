class Solution {
    public int countDigitOne(int n) {
        long ans=0;
        for(long i=1;i<=n;i*=10){
            long d=n/i;
            long r=n%i;
            ans+=(d+8)/10*i+(d%10==1?r+1:0);
        }
        return (int)ans;
    }
}