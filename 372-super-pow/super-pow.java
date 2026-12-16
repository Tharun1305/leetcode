class Solution {
    public int superPow(int a,int[] b) {
        int r=1;
        a%=1337;
        for(int n:b) r=pow(r,10)*pow(a,n)%1337;
        return r;
    }
    private int pow(int a,int n) {
        int r=1;
        while(n>0) {
            if((n&1)==1) r=r*a%1337;
            a=a*a%1337;
            n>>=1;
        }
        return r;
    }
}